package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.StatusPagamento;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "pagamentos")
@Getter
@Setter
@NoArgsConstructor
public class PagamentoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String codigoPagamento;

    private Long intencaoCompraId;
    private Long veiculoId;
    private String cpfCliente;
    private String nomeCliente;
    private String telefoneCliente;
    private BigDecimal valor;

    @Enumerated(EnumType.STRING)
    private StatusPagamento status;

    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;
}
