package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.*;
import com.revenda.veiculos.domain.port.out.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class ProcessarWebhookPagamentoUseCaseTest {

    private PagamentoRepositoryPort pagamentoRepository;
    private IntencaoCompraRepositoryPort intencaoRepository;
    private VeiculoRepositoryPort veiculoRepository;
    private VendaRepositoryPort vendaRepository;
    private HistoricoRepositoryPort historicoRepository;
    private ProcessarWebhookPagamentoUseCaseImpl processarWebhookUseCase;

    @BeforeEach
    void setup() {
        pagamentoRepository = mock(PagamentoRepositoryPort.class);
        intencaoRepository = mock(IntencaoCompraRepositoryPort.class);
        veiculoRepository = mock(VeiculoRepositoryPort.class);
        vendaRepository = mock(VendaRepositoryPort.class);
        historicoRepository = mock(HistoricoRepositoryPort.class);

        processarWebhookUseCase = new ProcessarWebhookPagamentoUseCaseImpl(
                pagamentoRepository, intencaoRepository, veiculoRepository, vendaRepository, historicoRepository);
    }

    @Test
    void deveEfetivarVendaQuandoWebhookInformarPagamentoEfetuado() {
        Pagamento pagamento = new Pagamento(1L, "cod-123", 1L, 10L, "12345678900", "João Silva", "11999998888",
                new BigDecimal("120000.00"), StatusPagamento.AGUARDANDO_PAGAMENTO, LocalDateTime.now(), LocalDateTime.now());
        Veiculo veiculo = new Veiculo(10L, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.RESERVADO, null, null);
        IntencaoCompra intencao = new IntencaoCompra(1L, 10L, "12345678900", "João Silva", "11999998888", LocalDateTime.now(), StatusIntencao.AGUARDANDO_PAGAMENTO);

        when(pagamentoRepository.buscarPorCodigoPagamento("cod-123")).thenReturn(Optional.of(pagamento));
        when(veiculoRepository.buscarPorId(10L)).thenReturn(Optional.of(veiculo));
        when(intencaoRepository.buscarPorId(1L)).thenReturn(Optional.of(intencao));

        Pagamento resultado = processarWebhookUseCase.executar("cod-123", StatusPagamento.EFETUADO);

        assertEquals(StatusPagamento.EFETUADO, resultado.getStatus());
        assertEquals(StatusVeiculo.VENDIDO, veiculo.getStatus());
        assertEquals(StatusIntencao.APROVADA, intencao.getStatus());
        verify(vendaRepository, times(1)).salvar(any(Venda.class));
        verify(historicoRepository, times(1)).registrar(argThat(h -> h.getTipoAlteracao() == TipoAlteracao.VENDA));
    }

    @Test
    void deveManterPedidoAguardandoPagamentoQuandoWebhookInformarFalha() {
        Pagamento pagamento = new Pagamento(1L, "cod-123", 1L, 10L, "12345678900", "João Silva", "11999998888",
                new BigDecimal("120000.00"), StatusPagamento.AGUARDANDO_PAGAMENTO, LocalDateTime.now(), LocalDateTime.now());
        Veiculo veiculo = new Veiculo(10L, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.RESERVADO, null, null);
        IntencaoCompra intencao = new IntencaoCompra(1L, 10L, "12345678900", "João Silva", "11999998888", LocalDateTime.now(), StatusIntencao.AGUARDANDO_PAGAMENTO);

        when(pagamentoRepository.buscarPorCodigoPagamento("cod-123")).thenReturn(Optional.of(pagamento));
        when(veiculoRepository.buscarPorId(10L)).thenReturn(Optional.of(veiculo));
        when(intencaoRepository.buscarPorId(1L)).thenReturn(Optional.of(intencao));

        Pagamento resultado = processarWebhookUseCase.executar("cod-123", StatusPagamento.FALHA);

        assertEquals(StatusPagamento.AGUARDANDO_PAGAMENTO, resultado.getStatus());
        assertEquals(StatusVeiculo.RESERVADO, veiculo.getStatus());
        assertEquals(StatusIntencao.AGUARDANDO_PAGAMENTO, intencao.getStatus());
        verify(vendaRepository, never()).salvar(any());
        verify(historicoRepository, times(1)).registrar(argThat(h -> h.getTipoAlteracao() == TipoAlteracao.PAGAMENTO));
    }

    @Test
    void deveCancelarPedidoEDevolverVeiculoParaVitrineQuandoWebhookInformarCancelado() {
        Pagamento pagamento = new Pagamento(1L, "cod-123", 1L, 10L, "12345678900", "João Silva", "11999998888",
                new BigDecimal("120000.00"), StatusPagamento.AGUARDANDO_PAGAMENTO, LocalDateTime.now(), LocalDateTime.now());
        Veiculo veiculo = new Veiculo(10L, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.RESERVADO, null, null);
        IntencaoCompra intencao = new IntencaoCompra(1L, 10L, "12345678900", "João Silva", "11999998888", LocalDateTime.now(), StatusIntencao.AGUARDANDO_PAGAMENTO);

        when(pagamentoRepository.buscarPorCodigoPagamento("cod-123")).thenReturn(Optional.of(pagamento));
        when(veiculoRepository.buscarPorId(10L)).thenReturn(Optional.of(veiculo));
        when(intencaoRepository.buscarPorId(1L)).thenReturn(Optional.of(intencao));

        Pagamento resultado = processarWebhookUseCase.executar("cod-123", StatusPagamento.CANCELADO);

        assertEquals(StatusPagamento.CANCELADO, resultado.getStatus());
        assertEquals(StatusVeiculo.DISPONIVEL, veiculo.getStatus());
        assertEquals(StatusIntencao.CANCELADA, intencao.getStatus());
        verify(vendaRepository, never()).salvar(any());
    }

}
