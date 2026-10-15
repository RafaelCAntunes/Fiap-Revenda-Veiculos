package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.StatusVeiculo;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.in.ListarVitrineUseCase;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;

import java.util.List;

public class ListarVitrineUseCaseImpl implements ListarVitrineUseCase {

    private final VeiculoRepositoryPort veiculoRepository;

    public ListarVitrineUseCaseImpl(VeiculoRepositoryPort veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    @Override
    public List<Veiculo> executar() {
        return veiculoRepository.buscarPorStatusOrdenadoPorPrecoAsc(StatusVeiculo.DISPONIVEL);
    }
}
