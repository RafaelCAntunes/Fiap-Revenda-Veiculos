package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.*;
import com.revenda.veiculos.domain.port.in.IniciarPagamentoVendaUseCase;
import com.revenda.veiculos.domain.port.out.*;

import java.time.LocalDateTime;

public class IniciarPagamentoVendaUseCaseImpl implements IniciarPagamentoVendaUseCase {

    private final IntencaoCompraRepositoryPort intencaoRepository;
    private final VeiculoRepositoryPort veiculoRepository;
    private final PagamentoRepositoryPort pagamentoRepository;
    private final HistoricoRepositoryPort historicoRepository;
    private final GatewayPagamentoPort gatewayPagamento;

    public IniciarPagamentoVendaUseCaseImpl(IntencaoCompraRepositoryPort intencaoRepository,
                                            VeiculoRepositoryPort veiculoRepository,
                                            PagamentoRepositoryPort pagamentoRepository,
                                            HistoricoRepositoryPort historicoRepository,
                                            GatewayPagamentoPort gatewayPagamento) {
        this.intencaoRepository = intencaoRepository;
        this.veiculoRepository = veiculoRepository;
        this.pagamentoRepository = pagamentoRepository;
        this.historicoRepository = historicoRepository;
        this.gatewayPagamento = gatewayPagamento;
    }

    @Override
    public Pagamento executar(Long intencaoCompraId) {
        LocalDateTime agora = LocalDateTime.now();

        IntencaoCompra intencao = intencaoRepository.buscarPorId(intencaoCompraId)
                .orElseThrow(() -> new IllegalArgumentException("Intenção de compra não encontrada com o ID: " + intencaoCompraId));

        if (!StatusIntencao.PENDENTE.equals(intencao.getStatus())) {
            throw new IllegalStateException("Esta intenção de compra não está mais pendente para iniciar pagamento.");
        }

        Veiculo veiculo = veiculoRepository.buscarPorId(intencao.getVeiculoId())
                .orElseThrow(() -> new IllegalArgumentException("Veículo relacionado não encontrado."));

        if (!veiculo.estaDisponivel()) {
            throw new IllegalStateException("Este veículo não está disponível na vitrine.");
        }

        String codigoPagamento = gatewayPagamento.iniciarCobranca(
                intencao.getCpfCliente(), veiculo.getId(), veiculo.getPreco());

        veiculo.setStatus(StatusVeiculo.RESERVADO);
        veiculo.setDataUltimaAlteracao(agora);
        veiculoRepository.salvar(veiculo);

        intencao.setStatus(StatusIntencao.AGUARDANDO_PAGAMENTO);
        intencaoRepository.salvar(intencao);

        Pagamento pagamento = new Pagamento(
                null,
                codigoPagamento,
                intencao.getId(),
                veiculo.getId(),
                intencao.getCpfCliente(),
                intencao.getNomeCliente(),
                intencao.getTelefoneCliente(),
                veiculo.getPreco(),
                StatusPagamento.AGUARDANDO_PAGAMENTO,
                agora,
                agora
        );
        Pagamento pagamentoSalvo = pagamentoRepository.salvar(pagamento);

        String descricao = String.format("Veículo reservado aguardando pagamento. Código: %s (Cliente: %s)",
                codigoPagamento, intencao.getNomeCliente());
        historicoRepository.registrar(new HistoricoAlteracao(null, veiculo.getId(), TipoAlteracao.RESERVA, descricao, agora));

        return pagamentoSalvo;
    }
}
