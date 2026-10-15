package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.IntencaoCompra;
import java.util.List;

public interface ListarIntencoesCompraUseCase {
    List<IntencaoCompra> executar();
}
