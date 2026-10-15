package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.StatusVeiculo;
import com.revenda.veiculos.domain.model.TipoAlteracao;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.out.HistoricoRepositoryPort;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class EditarVeiculoUseCaseTest {

    private VeiculoRepositoryPort veiculoRepository;
    private HistoricoRepositoryPort historicoRepository;
    private EditarVeiculoUseCaseImpl editarVeiculoUseCase;

    @BeforeEach
    void setup() {
        veiculoRepository = mock(VeiculoRepositoryPort.class);
        historicoRepository = mock(HistoricoRepositoryPort.class);
        editarVeiculoUseCase = new EditarVeiculoUseCaseImpl(veiculoRepository, historicoRepository);
    }

    @Test
    void deveRegistrarApenasOsCamposAlteradosNoHistorico() {
        Veiculo existente = new Veiculo(1L, "Honda", "Civic", 2020, "Prata", new BigDecimal("90000.00"), StatusVeiculo.DISPONIVEL, null, null);
        Veiculo alteracao = new Veiculo(null, null, null, null, "Preto", new BigDecimal("95000.00"), null, null, null);

        when(veiculoRepository.buscarPorId(1L)).thenReturn(Optional.of(existente));
        when(veiculoRepository.salvar(any())).thenAnswer(i -> i.getArgument(0));

        Veiculo atualizado = editarVeiculoUseCase.executar(1L, alteracao);

        assertEquals("Preto", atualizado.getCor());
        assertEquals(new BigDecimal("95000.00"), atualizado.getPreco());
        verify(historicoRepository, times(1)).registrar(argThat(h ->
                h.getTipoAlteracao() == TipoAlteracao.EDICAO &&
                        h.getDescricao().contains("Cor: 'Prata' -> 'Preto'") &&
                        h.getDescricao().contains("Preço: R$90000.00 -> R$95000.00")
        ));
    }

    @Test
    void deveLancarExcecaoAoTentarEditarVeiculoVendido() {
        Veiculo vendido = new Veiculo(1L, "Honda", "Civic", 2020, "Prata", new BigDecimal("90000.00"), StatusVeiculo.VENDIDO, null, null);
        Veiculo alteracao = new Veiculo(null, null, null, null, "Preto", new BigDecimal("95000.00"), null, null, null);

        when(veiculoRepository.buscarPorId(1L)).thenReturn(Optional.of(vendido));

        IllegalStateException exception = assertThrows(IllegalStateException.class, () ->
                editarVeiculoUseCase.executar(1L, alteracao));

        assertEquals("Não é possível alterar dados de um veículo já vendido.", exception.getMessage());
        verify(veiculoRepository, never()).salvar(any());
    }
}