package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.Pagamento;

public interface IniciarPagamentoVendaUseCase {
    Pagamento executar(Long intencaoCompraId);
}
