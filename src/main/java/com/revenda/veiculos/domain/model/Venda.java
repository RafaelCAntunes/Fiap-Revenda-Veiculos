package com.revenda.veiculos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Venda {
    private Long id;
    private Long veiculoId;
    private Long intencaoCompraId;
    private String cpfComprador;
    private String nomeCliente;
    private String telefoneCliente;
    private BigDecimal valorVenda;
    private LocalDateTime dataVenda;
}
