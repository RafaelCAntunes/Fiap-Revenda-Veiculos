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
public class Veiculo {
    private Long id;
    private String marca;
    private String modelo;
    private Integer ano;
    private String cor;
    private BigDecimal preco;
    private StatusVeiculo status;
    private LocalDateTime dataCadastro;
    private LocalDateTime dataUltimaAlteracao;

    public boolean estaDisponivel() {
        return StatusVeiculo.DISPONIVEL.equals(this.status);
    }

    public boolean estaVendido() {
        return StatusVeiculo.VENDIDO.equals(this.status);
    }
}
