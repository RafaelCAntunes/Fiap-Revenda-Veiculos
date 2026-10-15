package com.revenda.veiculos.domain.usecase;

import com.revenda.veiculos.domain.model.StatusVeiculo;
import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.port.in.ListarVeiculosVendidosUseCase;
import com.revenda.veiculos.domain.port.out.VeiculoRepositoryPort;

import java.util.List;

public class ListarVeiculosVendidosUseCaseImpl implements ListarVeiculosVendidosUseCase {

    private final VeiculoRepositoryPort veiculoRepository;

    public ListarVeiculosVendidosUseCaseImpl(VeiculoRepositoryPort veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    @Override
    public List<Veiculo> executar() {
        return veiculoRepository.buscarPorStatusOrdenadoPorPrecoAsc(StatusVeiculo.VENDIDO);
    }
}
