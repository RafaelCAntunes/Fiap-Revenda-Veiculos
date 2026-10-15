package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.StatusVeiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SpringDataVeiculoRepository extends JpaRepository<VeiculoEntity, Long> {
    List<VeiculoEntity> findByStatusOrderByPrecoAsc(StatusVeiculo status);
}
