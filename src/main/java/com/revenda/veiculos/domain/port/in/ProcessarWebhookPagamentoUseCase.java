package com.revenda.veiculos.domain.port.in;

import com.revenda.veiculos.domain.model.Pagamento;
import com.revenda.veiculos.domain.model.StatusPagamento;

public interface ProcessarWebhookPagamentoUseCase {
    Pagamento executar(String codigoPagamento, StatusPagamento status);
}
