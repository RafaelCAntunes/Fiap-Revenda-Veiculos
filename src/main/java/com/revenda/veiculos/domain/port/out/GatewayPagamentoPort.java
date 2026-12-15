package com.revenda.veiculos.domain.port.out;

import java.math.BigDecimal;

public interface GatewayPagamentoPort {
    String iniciarCobranca(String cpf, Long veiculoId, BigDecimal valor);
}
