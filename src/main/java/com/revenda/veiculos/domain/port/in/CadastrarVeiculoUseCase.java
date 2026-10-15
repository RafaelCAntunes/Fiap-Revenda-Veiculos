package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.Veiculo;

public interface CadastrarVeiculoUseCase {
    Veiculo executar(Veiculo veiculo);
}
