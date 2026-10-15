package com.revenda.veiculos.domain.port.out;

import java.math.BigDecimal;

public interface GatewayPagamentoPort {
    boolean processarPagamento(String cpf, Long veiculoId, BigDecimal valor);
}
