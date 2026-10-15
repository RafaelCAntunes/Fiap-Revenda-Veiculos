package com.revenda.veiculos.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class IntencaoCompra {
    private Long id;
    private Long veiculoId;
    private String cpfCliente;
    private String nomeCliente;
    private String telefoneCliente;
    private LocalDateTime dataIntencao;
    private StatusIntencao status;

    public boolean estaExspirada48Horas(LocalDateTime agora) {
        return this.dataIntencao.plusHours(48).isBefore(agora);
    }
}
