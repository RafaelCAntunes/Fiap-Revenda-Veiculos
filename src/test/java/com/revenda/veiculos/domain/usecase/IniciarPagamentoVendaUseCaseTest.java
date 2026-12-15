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

class IniciarPagamentoVendaUseCaseTest {

    private IntencaoCompraRepositoryPort intencaoRepository;
    private VeiculoRepositoryPort veiculoRepository;
    private PagamentoRepositoryPort pagamentoRepository;
    private HistoricoRepositoryPort historicoRepository;
    private GatewayPagamentoPort gatewayPagamento;
    private IniciarPagamentoVendaUseCaseImpl iniciarPagamentoVendaUseCase;

    @BeforeEach
    void setup() {
        intencaoRepository = mock(IntencaoCompraRepositoryPort.class);
        veiculoRepository = mock(VeiculoRepositoryPort.class);
        pagamentoRepository = mock(PagamentoRepositoryPort.class);
        historicoRepository = mock(HistoricoRepositoryPort.class);
        gatewayPagamento = mock(GatewayPagamentoPort.class);

        iniciarPagamentoVendaUseCase = new IniciarPagamentoVendaUseCaseImpl(
                intencaoRepository, veiculoRepository, pagamentoRepository, historicoRepository, gatewayPagamento);
    }

    @Test
    void deveReservarVeiculoEGerarPagamentoAguardandoConfirmacao() {
        IntencaoCompra intencao = new IntencaoCompra(1L, 10L, "12345678900", "João Silva", "11999998888", LocalDateTime.now(), StatusIntencao.PENDENTE);
        Veiculo veiculo = new Veiculo(10L, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.DISPONIVEL, null, null);

        when(intencaoRepository.buscarPorId(1L)).thenReturn(Optional.of(intencao));
        when(veiculoRepository.buscarPorId(10L)).thenReturn(Optional.of(veiculo));
        when(gatewayPagamento.iniciarCobranca("12345678900", 10L, veiculo.getPreco())).thenReturn("cod-pag-123");
        when(pagamentoRepository.salvar(any(Pagamento.class))).thenAnswer(i -> i.getArgument(0));

        Pagamento pagamento = iniciarPagamentoVendaUseCase.executar(1L);

        assertEquals("cod-pag-123", pagamento.getCodigoPagamento());
        assertEquals(StatusPagamento.AGUARDANDO_PAGAMENTO, pagamento.getStatus());
        assertEquals(StatusVeiculo.RESERVADO, veiculo.getStatus());
        assertEquals(StatusIntencao.AGUARDANDO_PAGAMENTO, intencao.getStatus());
        verify(historicoRepository, times(1)).registrar(argThat(h -> h.getTipoAlteracao() == TipoAlteracao.RESERVA));
    }

    @Test
    void deveBloquearInicioDePagamentoQuandoVeiculoJaEstiverReservadoOuVendido() {
        IntencaoCompra intencao = new IntencaoCompra(1L, 10L, "12345678900", "João Silva", "11999998888", LocalDateTime.now(), StatusIntencao.PENDENTE);
        Veiculo veiculo = new Veiculo(10L, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.RESERVADO, null, null);

        when(intencaoRepository.buscarPorId(1L)).thenReturn(Optional.of(intencao));
        when(veiculoRepository.buscarPorId(10L)).thenReturn(Optional.of(veiculo));

        IllegalStateException ex = assertThrows(IllegalStateException.class, () -> iniciarPagamentoVendaUseCase.executar(1L));

        assertEquals("Este veículo não está disponível na vitrine.", ex.getMessage());
        verify(pagamentoRepository, never()).salvar(any());
    }
}
