package com.revenda.veiculos.infra.adapter.in.rest.dto;

import com.revenda.veiculos.domain.model.StatusPagamento;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record WebhookPagamentoRequestDTO(
        @NotBlank(message = "Código do pagamento é obrigatório") String codigoPagamento,
        @NotNull(message = "Status do pagamento é obrigatório") StatusPagamento status
) {}
