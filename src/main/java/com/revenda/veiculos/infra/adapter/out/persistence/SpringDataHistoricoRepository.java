package com.revenda.veiculos.infra.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SpringDataHistoricoRepository extends JpaRepository<HistoricoAlteracaoEntity, Long> {
    List<HistoricoAlteracaoEntity> findByVeiculoIdOrderByDataHoraDesc(Long veiculoId);
}
