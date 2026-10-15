package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.Veiculo;

public interface EditarVeiculoUseCase {
    Veiculo executar(Long id, Veiculo dadosAtualizados);
}
