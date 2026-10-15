package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.StatusIntencao;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "intencoes_compra")
@Getter
@Setter
@NoArgsConstructor
public class IntencaoCompraEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long veiculoId;
    private String cpfCliente;
    private String nomeCliente;
    private String telefoneCliente;
    private LocalDateTime dataIntencao;

    @Enumerated(EnumType.STRING)
    private StatusIntencao status;
}
