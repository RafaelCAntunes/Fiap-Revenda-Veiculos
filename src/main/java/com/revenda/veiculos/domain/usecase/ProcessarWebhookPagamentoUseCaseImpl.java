package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.*;
import com.revenda.veiculos.domain.port.in.ProcessarWebhookPagamentoUseCase;
import com.revenda.veiculos.domain.port.out.*;

import java.time.LocalDateTime;
import java.util.Locale;

public class ProcessarWebhookPagamentoUseCaseImpl implements ProcessarWebhookPagamentoUseCase {

    private final PagamentoRepositoryPort pagamentoRepository;
    private final IntencaoCompraRepositoryPort intencaoRepository;
    private final VeiculoRepositoryPort veiculoRepository;
    private final VendaRepositoryPort vendaRepository;
    private final HistoricoRepositoryPort historicoRepository;

    public ProcessarWebhookPagamentoUseCaseImpl(PagamentoRepositoryPort pagamentoRepository,
                                              IntencaoCompraRepositoryPort intencaoRepository,
                                              VeiculoRepositoryPort veiculoRepository,
                                              VendaRepositoryPort vendaRepository,
                                              HistoricoRepositoryPort historicoRepository) {
        this.pagamentoRepository = pagamentoRepository;
        this.intencaoRepository = intencaoRepository;
        this.veiculoRepository = veiculoRepository;
        this.vendaRepository = vendaRepository;
        this.historicoRepository = historicoRepository;
    }

    @Override
    public Pagamento executar(String codigoPagamento, StatusPagamento statusRecebido) {
        if (statusRecebido == null || StatusPagamento.AGUARDANDO_PAGAMENTO.equals(statusRecebido)) {
            throw new IllegalArgumentException("Status de webhook inválido. Informe EFETUADO, FALHA ou CANCELADO.");
        }

        LocalDateTime agora = LocalDateTime.now();

        Pagamento pagamento = pagamentoRepository.buscarPorCodigoPagamento(codigoPagamento)
                .orElseThrow(() -> new IllegalArgumentException("Pagamento não encontrado para o código: " + codigoPagamento));

        if (pagamento.isFinalizado()) {
            throw new IllegalStateException("Este pagamento já foi finalizado anteriormente com status: " + pagamento.getStatus());
        }

        Veiculo veiculo = veiculoRepository.buscarPorId(pagamento.getVeiculoId())
                .orElseThrow(() -> new IllegalArgumentException("Veículo relacionado não encontrado."));

        IntencaoCompra intencao = intencaoRepository.buscarPorId(pagamento.getIntencaoCompraId())
                .orElseThrow(() -> new IllegalArgumentException("Intenção de compra relacionada não encontrada."));


        switch (statusRecebido) {
            case EFETUADO -> {
                pagamento.setStatus(StatusPagamento.EFETUADO);
                pagamento.setDataAtualizacao(agora);
                pagamentoRepository.salvar(pagamento);

                veiculo.setStatus(StatusVeiculo.VENDIDO);
                veiculo.setDataUltimaAlteracao(agora);
                veiculoRepository.salvar(veiculo);

                intencao.setStatus(StatusIntencao.APROVADA);
                intencaoRepository.salvar(intencao);

                Venda venda = new Venda(
                        null,
                        veiculo.getId(),
                        intencao.getId(),
                        pagamento.getCpfCliente(),
                        pagamento.getNomeCliente(),
                        pagamento.getTelefoneCliente(),
                        pagamento.getValor(),
                        agora
                );
                vendaRepository.salvar(venda);

                String descricao = String.format("Venda efetivada para o cliente: %s (CPF: %s). Valor final: R$%.2f",
                        pagamento.getNomeCliente(), pagamento.getCpfCliente(), pagamento.getValor());
                historicoRepository.registrar(new HistoricoAlteracao(null, veiculo.getId(), TipoAlteracao.VENDA, descricao, agora));
            }
            case FALHA -> {
                pagamento.setStatus(StatusPagamento.AGUARDANDO_PAGAMENTO);
                pagamento.setDataAtualizacao(agora);
                pagamentoRepository.salvar(pagamento);

                String descricao = "Falha na tentativa de pagamento (Código: " + codigoPagamento + "). Pedido mantido aguardando nova tentativa.";
                historicoRepository.registrar(new HistoricoAlteracao(null, veiculo.getId(), TipoAlteracao.PAGAMENTO, descricao, agora));
            }
            case CANCELADO -> cancelarCompraELiberarVeiculo(pagamento, intencao, veiculo, agora,
                    "Pagamento cancelado pelo gateway (Código: " + codigoPagamento + "). Veículo devolvido para a vitrine.");
            default -> throw new IllegalArgumentException("Status não suportado.");
        }

        return pagamento;
    }

    private void cancelarCompraELiberarVeiculo(Pagamento pagamento, IntencaoCompra intencao, Veiculo veiculo,
                                               LocalDateTime agora, String motivoHistorico) {
        pagamento.setStatus(StatusPagamento.CANCELADO);
        pagamento.setDataAtualizacao(agora);
        pagamentoRepository.salvar(pagamento);

        intencao.setStatus(StatusIntencao.CANCELADA);
        intencaoRepository.salvar(intencao);

        veiculo.setStatus(StatusVeiculo.DISPONIVEL);
        veiculo.setDataUltimaAlteracao(agora);
        veiculoRepository.salvar(veiculo);

        historicoRepository.registrar(new HistoricoAlteracao(null, veiculo.getId(), TipoAlteracao.PAGAMENTO, motivoHistorico, agora));
    }
}
