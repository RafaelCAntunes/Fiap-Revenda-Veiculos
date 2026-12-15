package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.*;
import com.revenda.veiculos.domain.port.in.ExpirarPagamentosPendentesUseCase;
import com.revenda.veiculos.domain.port.out.*;

import java.time.LocalDateTime;
import java.util.List;

public class ExpirarPagamentosPendentesUseCaseImpl implements ExpirarPagamentosPendentesUseCase {

    private final PagamentoRepositoryPort pagamentoRepository;
    private final IntencaoCompraRepositoryPort intencaoRepository;
    private final VeiculoRepositoryPort veiculoRepository;
    private final HistoricoRepositoryPort historicoRepository;

    public ExpirarPagamentosPendentesUseCaseImpl(PagamentoRepositoryPort pagamentoRepository,
                                                IntencaoCompraRepositoryPort intencaoRepository,
                                                VeiculoRepositoryPort veiculoRepository,
                                                HistoricoRepositoryPort historicoRepository) {
        this.pagamentoRepository = pagamentoRepository;
        this.intencaoRepository = intencaoRepository;
        this.veiculoRepository = veiculoRepository;
        this.historicoRepository = historicoRepository;
    }

    @Override
    public int executar() {
        LocalDateTime agora = LocalDateTime.now();
        LocalDateTime limite = agora.minusHours(48);

        List<Pagamento> expirados = pagamentoRepository.buscarPendentesExpiradosAntesDe(limite);

        for (Pagamento pagamento : expirados) {
            pagamento.setStatus(StatusPagamento.CANCELADO);
            pagamento.setDataAtualizacao(agora);
            pagamentoRepository.salvar(pagamento);

            intencaoRepository.buscarPorId(pagamento.getIntencaoCompraId()).ifPresent(intencao -> {
                intencao.setStatus(StatusIntencao.CANCELADA);
                intencaoRepository.salvar(intencao);
            });

            veiculoRepository.buscarPorId(pagamento.getVeiculoId()).ifPresent(veiculo -> {
                veiculo.setStatus(StatusVeiculo.DISPONIVEL);
                veiculo.setDataUltimaAlteracao(agora);
                veiculoRepository.salvar(veiculo);

                String descricao = "Compra cancelada automaticamente por falta de pagamento após 48h (Código: "
                        + pagamento.getCodigoPagamento() + "). Veículo retornou para a vitrine.";
                historicoRepository.registrar(new HistoricoAlteracao(null, veiculo.getId(), TipoAlteracao.PAGAMENTO, descricao, agora));
            });
        }

        return expirados.size();
    }
}
