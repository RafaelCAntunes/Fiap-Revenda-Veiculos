package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.IntencaoCompra;

public interface RegistrarIntencaoCompraUseCase {
    IntencaoCompra executar(Long veiculoId, String cpfCliente, String nomeCliente, String telefoneCliente);
}
