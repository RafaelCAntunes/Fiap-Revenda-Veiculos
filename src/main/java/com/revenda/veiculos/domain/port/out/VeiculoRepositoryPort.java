package com.revenda.veiculos.domain.port.out;

import com.revenda.veiculos.domain.model.Veiculo;
import com.revenda.veiculos.domain.model.StatusVeiculo;
import java.util.List;
import java.util.Optional;

public interface VeiculoRepositoryPort {
    Veiculo salvar(Veiculo veiculo);
    Optional<Veiculo> buscarPorId(Long id);
    List<Veiculo> buscarPorStatusOrdenadoPorPrecoAsc(StatusVeiculo status);
}
