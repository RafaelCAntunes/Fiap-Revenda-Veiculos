package com.revenda.veiculos.infra.adapter.out.payment;

import com.revenda.veiculos.domain.port.out.GatewayPagamentoPort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class MockGatewayPagamentoAdapter implements GatewayPagamentoPort {

    @Override
    public String iniciarCobranca(String cpf, Long veiculoId, BigDecimal valor) {
        return UUID.randomUUID().toString();
    }
}
