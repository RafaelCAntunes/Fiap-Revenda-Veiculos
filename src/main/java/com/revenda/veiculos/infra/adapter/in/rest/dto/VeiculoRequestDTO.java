package com.revenda.veiculos.infra.adapter.in.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record VeiculoRequestDTO(
        @NotBlank(message = "A marca é obrigatória") String marca,
        @NotBlank(message = "O modelo é obrigatório") String modelo,
        @NotNull(message = "O ano é obrigatório") Integer ano,
        @NotBlank(message = "A cor é obrigatória") String cor,
        @NotNull(message = "O preço é obrigatório") BigDecimal preco
) {}
