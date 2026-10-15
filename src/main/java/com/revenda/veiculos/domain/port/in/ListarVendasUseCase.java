package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.Venda;
import java.util.List;

public interface ListarVendasUseCase {
    List<Venda> executar();
}
