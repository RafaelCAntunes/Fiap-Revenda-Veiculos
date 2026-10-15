package com.revenda.veiculos.infra.adapter.out.persistence;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "vendas")
@Getter
@Setter
@NoArgsConstructor
public class VendaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long veiculoId;
    private Long intencaoCompraId;
    private String cpfComprador;
    private String nomeCliente;
    private String telefoneCliente;
    private BigDecimal valorVenda;
    private LocalDateTime dataVenda;
}
