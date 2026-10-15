package com.revenda.veiculos.infra.adapter.in.rest.dto;

import jakarta.validation.constraints.NotNull;

public record EfetivarVendaRequestDTO(
        @NotNull(message = "ID da intenção de compra é obrigatório") Long intencaoCompraId
) {}
