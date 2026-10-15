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
public class HistoricoAlteracao {
    private Long id;
    private Long veiculoId;
    private TipoAlteracao tipoAlteracao;
    private String descricao;
    private LocalDateTime dataHora;
}
