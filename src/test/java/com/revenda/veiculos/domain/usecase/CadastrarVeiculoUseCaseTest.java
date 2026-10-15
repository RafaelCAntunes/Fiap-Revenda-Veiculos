package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.StatusVeiculo;
import com.revenda.veiculos.domain.model.TipoAlteracao;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.out.HistoricoRepositoryPort;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class CadastrarVeiculoUseCaseTest {

    private VeiculoRepositoryPort veiculoRepository;
    private HistoricoRepositoryPort historicoRepository;
    private CadastrarVeiculoUseCaseImpl cadastrarVeiculoUseCase;

    @BeforeEach
    void setup() {
        veiculoRepository = mock(VeiculoRepositoryPort.class);
        historicoRepository = mock(HistoricoRepositoryPort.class);
        cadastrarVeiculoUseCase = new CadastrarVeiculoUseCaseImpl(veiculoRepository, historicoRepository);
    }

    @Test
    void deveCadastrarVeiculoComoDisponivelERegistrarHistorico() {
        Veiculo novoVeiculo = new Veiculo(null, "Ford", "Fiesta", 2020, "Preto", new BigDecimal("50000.00"), null, null, null);
        Veiculo veiculoSalvo = new Veiculo(1L, "Ford", "Fiesta", 2020, "Preto", new BigDecimal("50000.00"), StatusVeiculo.DISPONIVEL, null, null);

        when(veiculoRepository.salvar(any(Veiculo.class))).thenReturn(veiculoSalvo);

        Veiculo resultado = cadastrarVeiculoUseCase.executar(novoVeiculo);

        assertEquals(StatusVeiculo.DISPONIVEL, resultado.getStatus());
        assertNotNull(novoVeiculo.getDataCadastro());
        assertNotNull(novoVeiculo.getDataUltimaAlteracao());

        verify(historicoRepository, times(1)).registrar(argThat(historico ->
                historico.getTipoAlteracao() == TipoAlteracao.CADASTRO &&
                        historico.getDescricao().contains("Marca=Ford")
        ));
    }
}