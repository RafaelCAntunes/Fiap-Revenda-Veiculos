package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.Venda;

public interface EfetivarVendaUseCase {
    Venda executar(Long intencaoCompraId);
}
