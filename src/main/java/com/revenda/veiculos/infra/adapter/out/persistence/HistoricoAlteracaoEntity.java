package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.TipoAlteracao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "historicos_alteracao")
@Getter
@Setter
@NoArgsConstructor
public class HistoricoAlteracaoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long veiculoId;

    @Enumerated(EnumType.STRING)
    private TipoAlteracao tipoAlteracao;

    private String descricao;
    private LocalDateTime dataHora;
}
