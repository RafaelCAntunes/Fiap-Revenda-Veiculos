package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.*;
import com.revenda.veiculos.domain.port.in.EfetivarVendaUseCase;
import com.revenda.veiculos.domain.port.out.*;

import java.time.LocalDateTime;

public class EfetivarVendaUseCaseImpl implements EfetivarVendaUseCase {

    private final IntencaoCompraRepositoryPort intencaoRepository;
    private final VeiculoRepositoryPort veiculoRepository;
    private final VendaRepositoryPort vendaRepository;
    private final HistoricoRepositoryPort historicoRepository;
    private final GatewayPagamentoPort gatewayPagamento;

    public EfetivarVendaUseCaseImpl(IntencaoCompraRepositoryPort intencaoRepository,
                                   VeiculoRepositoryPort veiculoRepository,
                                   VendaRepositoryPort vendaRepository,
                                   HistoricoRepositoryPort historicoRepository,
                                   GatewayPagamentoPort gatewayPagamento) {
        this.intencaoRepository = intencaoRepository;
        this.veiculoRepository = veiculoRepository;
        this.vendaRepository = vendaRepository;
        this.historicoRepository = historicoRepository;
        this.gatewayPagamento = gatewayPagamento;
    }

    @Override
    public Venda executar(Long intencaoCompraId) {
        LocalDateTime agora = LocalDateTime.now();

        IntencaoCompra intencao = intencaoRepository.buscarPorId(intencaoCompraId)
                .orElseThrow(() -> new IllegalArgumentException("Intenção de compra não encontrada com o ID: " + intencaoCompraId));

        if (intencao.estaExspirada48Horas(agora)) {
            intencao.setStatus(StatusIntencao.CANCELADA_EXPIRADA);
            intencaoRepository.salvar(intencao);
            throw new IllegalStateException("Esta intenção de compra expirou o prazo limite de 48 horas.");
        }

        Veiculo veiculo = veiculoRepository.buscarPorId(intencao.getVeiculoId())
                .orElseThrow(() -> new IllegalArgumentException("Veículo relacionado não encontrado."));

        if (veiculo.estaVendido()) {
            throw new IllegalStateException("Este veículo já foi vendido.");
        }

        boolean sucessoPagamento = gatewayPagamento.processarPagamento(
                intencao.getCpfCliente(), veiculo.getId(), veiculo.getPreco());

        if (!sucessoPagamento) {
            throw new IllegalStateException("Falha na liquidação financeira.");
        }

        veiculo.setStatus(StatusVeiculo.VENDIDO);
        veiculo.setDataUltimaAlteracao(agora);
        veiculoRepository.salvar(veiculo);

        intencao.setStatus(StatusIntencao.APROVADA);
        intencaoRepository.salvar(intencao);

        Venda venda = new Venda(
                null,
                veiculo.getId(),
                intencao.getId(),
                intencao.getCpfCliente(),
                intencao.getNomeCliente(),
                intencao.getTelefoneCliente(),
                veiculo.getPreco(),
                agora
        );
        Venda vendaSalva = vendaRepository.salvar(venda);

        String delta = String.format("Venda efetivada para o cliente: %s (CPF: %s). Valor final: R$%.2f",
                intencao.getNomeCliente(), intencao.getCpfCliente(), veiculo.getPreco());
        HistoricoAlteracao historico = new HistoricoAlteracao(null, veiculo.getId(), TipoAlteracao.VENDA, delta, agora);
        historicoRepository.registrar(historico);

        return vendaSalva;
    }
}
