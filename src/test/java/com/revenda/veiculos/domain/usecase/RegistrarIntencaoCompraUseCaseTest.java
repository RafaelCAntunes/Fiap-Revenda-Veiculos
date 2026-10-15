package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.IntencaoCompra;
import com.revenda.veiculos.domain.model.StatusIntencao;
import com.revenda.veiculos.domain.model.StatusVeiculo;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.out.IntencaoCompraRepositoryPort;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class RegistrarIntencaoCompraUseCaseTest {

    private VeiculoRepositoryPort veiculoRepository;
    private IntencaoCompraRepositoryPort intencaoRepository;
    private RegistrarIntencaoCompraUseCaseImpl registrarIntencaoCompraUseCase;

    @BeforeEach
    void setup() {
        veiculoRepository = mock(VeiculoRepositoryPort.class);
        intencaoRepository = mock(IntencaoCompraRepositoryPort.class);
        registrarIntencaoCompraUseCase = new RegistrarIntencaoCompraUseCaseImpl(veiculoRepository, intencaoRepository);
    }

    @Test
    void deveRegistrarIntencaoComStatusPendenteParaVeiculoDisponivel() {
        Veiculo veiculo = new Veiculo(10L, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.DISPONIVEL, null, null);

        when(veiculoRepository.buscarPorId(10L)).thenReturn(Optional.of(veiculo));
        when(intencaoRepository.salvar(any(IntencaoCompra.class))).thenAnswer(i -> i.getArgument(0));

        IntencaoCompra resultado = registrarIntencaoCompraUseCase.executar(10L, "12345678900", "João Silva", "11999998888");

        assertNotNull(resultado.getDataIntencao());
        assertEquals(StatusIntencao.PENDENTE, resultado.getStatus());
        assertEquals("João Silva", resultado.getNomeCliente());
    }

    @Test
    void deveLancarExcecaoAoTentarComprarVeiculoJaVendido() {
        Veiculo veiculo = new Veiculo(10L, "Toyota", "Corolla", 2022, "Preto", new BigDecimal("120000.00"), StatusVeiculo.VENDIDO, null, null);

        when(veiculoRepository.buscarPorId(10L)).thenReturn(Optional.of(veiculo));

        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->
                registrarIntencaoCompraUseCase.executar(10L, "12345678900", "João Silva", "11999998888"));

        assertEquals("Veículo não está mais disponível para venda.", exception.getMessage());
        verify(intencaoRepository, never()).salvar(any());
    }
}