package com.revenda.veiculos.infra.adapter.out.payment;

import com.revenda.veiculos.domain.port.out.GatewayPagamentoPort;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class MockGatewayPagamentoAdapter implements GatewayPagamentoPort {

    @Override
    public boolean processarPagamento(String cpf, Long veiculoId, BigDecimal valor) {
        return true; // Pagamento processado com sucesso sempre
    }
}
