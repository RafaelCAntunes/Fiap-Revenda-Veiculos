package com.revenda.veiculos.infra.adapter.in.rest.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record IntencaoCompraRequestDTO(
        @NotNull(message = "ID do veículo é obrigatório") Long veiculoId,
        @NotBlank(message = "CPF é obrigatório") String cpfCliente,
        @NotBlank(message = "Nome é obrigatório") String nomeCliente,
        @NotBlank(message = "Telefone é obrigatório") String telefoneCliente
) {}
