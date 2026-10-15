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

class EfetivarVendaUseCaseTest {

    private IntencaoCompraRepositoryPort intencaoRepository;
    private VeiculoRepositoryPort veiculoRepository;
    private VendaRepositoryPort vendaRepository;
    private HistoricoRepositoryPort historicoRepository;
    private GatewayPagamentoPort gatewayPagamento;
    private EfetivarVendaUseCaseImpl efetivarVendaUseCase;

    @BeforeEach
    void setup() {
        intencaoRepository = mock(IntencaoCompraRepositoryPort.class);
        veiculoRepository = mock(VeiculoRepositoryPort.class);
        vendaRepository = mock(VendaRepositoryPort.class);
        historicoRepository = mock(HistoricoRepositoryPort.class);
        gatewayPagamento = mock(GatewayPagamentoPort.class);

        efetivarVendaUseCase = new EfetivarVendaUseCaseImpl(
                intencaoRepository, veiculoRepository, vendaRepository, historicoRepository, gatewayPagamento);
    }

    @Test
    void deveEfetivarVendaComSucessoQuandoPagamentoAprovado() {
        Long intencaoId = 1L;
        Long veiculoId = 10L;
        String cpf = "12345678900";

        IntencaoCompra intencao = new IntencaoCompra(intencaoId, veiculoId, cpf, "João Silva", "11999998888", LocalDateTime.now(), StatusIntencao.PENDENTE);
        Veiculo veiculo = new Veiculo(veiculoId, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.DISPONIVEL, null, null);

        when(intencaoRepository.buscarPorId(intencaoId)).thenReturn(Optional.of(intencao));
        when(veiculoRepository.buscarPorId(veiculoId)).thenReturn(Optional.of(veiculo));
        when(gatewayPagamento.processarPagamento(cpf, veiculoId, veiculo.getPreco())).thenReturn(true);
        when(vendaRepository.salvar(any())).thenAnswer(invocation -> invocation.getArgument(0));

        Venda vendaRealizada = efetivarVendaUseCase.executar(intencaoId);

        assertNotNull(vendaRealizada);
        assertEquals(StatusVeiculo.VENDIDO, veiculo.getStatus());
        assertEquals(StatusIntencao.APROVADA, intencao.getStatus());
        assertEquals("João Silva", vendaRealizada.getNomeCliente());
        verify(historicoRepository, times(1)).registrar(argThat(h -> h.getTipoAlteracao() == TipoAlteracao.VENDA));
    }

    @Test
    void deveExpirarIntencaoCancelandoEBloqueandoVendaApos48Horas() {
        Long intencaoId = 1L;
        // Intenção criada há 49 horas
        IntencaoCompra intencaoAntiga = new IntencaoCompra(intencaoId, 10L, "12345678900", "João Silva", "11999998888", LocalDateTime.now().minusHours(49), StatusIntencao.PENDENTE);

        when(intencaoRepository.buscarPorId(intencaoId)).thenReturn(Optional.of(intencaoAntiga));

        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->
                efetivarVendaUseCase.executar(intencaoId));

        assertEquals("Esta intenção de compra expirou o prazo limite de 48 horas.", exception.getMessage());
        assertEquals(StatusIntencao.CANCELADA_EXPIRADA, intencaoAntiga.getStatus());
        verify(intencaoRepository, times(1)).salvar(intencaoAntiga); // Garante que atualizou o status pra cancelada
        verify(veiculoRepository, never()).salvar(any()); // Garante que não alterou o veículo
    }

    @Test
    void deveLancarExcecaoQuandoPagamentoFalhar() {
        Long intencaoId = 1L;
        Long veiculoId = 10L;

        IntencaoCompra intencao = new IntencaoCompra(intencaoId, veiculoId, "12345678900", "João Silva", "11999998888", LocalDateTime.now(), StatusIntencao.PENDENTE);
        Veiculo veiculo = new Veiculo(veiculoId, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.DISPONIVEL, null, null);

        when(intencaoRepository.buscarPorId(intencaoId)).thenReturn(Optional.of(intencao));
        when(veiculoRepository.buscarPorId(veiculoId)).thenReturn(Optional.of(veiculo));
        // Simulando falha no pagamento
        when(gatewayPagamento.processarPagamento(any(), any(), any())).thenReturn(false);

        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->
                efetivarVendaUseCase.executar(intencaoId));

        assertEquals("Falha na liquidação financeira.", exception.getMessage());
        assertEquals(StatusVeiculo.DISPONIVEL, veiculo.getStatus()); // Veículo deve continuar disponível
        verify(vendaRepository, never()).salvar(any());
    }
}