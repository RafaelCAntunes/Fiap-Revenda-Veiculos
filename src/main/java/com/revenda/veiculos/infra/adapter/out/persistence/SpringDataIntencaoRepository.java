package com.revenda.veiculos.infra.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SpringDataIntencaoRepository extends JpaRepository<IntencaoCompraEntity, Long> {
    List<IntencaoCompraEntity> findByVeiculoIdOrderByDataIntencaoAsc(Long veiculoId);
}
