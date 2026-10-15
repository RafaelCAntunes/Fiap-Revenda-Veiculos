package com.revenda.veiculos.domain.port.out;

import com.revenda.veiculos.domain.model.IntencaoCompra;
import java.util.List;
import java.util.Optional;

public interface IntencaoCompraRepositoryPort {
    IntencaoCompra salvar(IntencaoCompra intencao);
    Optional<IntencaoCompra> buscarPorId(Long id);
    List<IntencaoCompra> buscarPorVeiculoId(Long veiculoId);
    List<IntencaoCompra> buscarTodas();
}
