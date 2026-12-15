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
public class Pagamento {
    private Long id;
    private String codigoPagamento;
    private Long intencaoCompraId;
    private Long veiculoId;
    private String cpfCliente;
    private String nomeCliente;
    private String telefoneCliente;
    private BigDecimal valor;
    private StatusPagamento status;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataAtualizacao;


    public boolean isFinalizado() {
        return StatusPagamento.EFETUADO.equals(this.status)
                || StatusPagamento.CANCELADO.equals(this.status);
    }
}
