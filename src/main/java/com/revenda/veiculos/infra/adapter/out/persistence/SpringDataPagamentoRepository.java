package com.revenda.veiculos.infra.adapter.out.persistence;

import com.revenda.veiculos.domain.model.StatusPagamento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface SpringDataPagamentoRepository extends JpaRepository<PagamentoEntity, Long> {
    Optional<PagamentoEntity> findByCodigoPagamento(String codigoPagamento);
    List<PagamentoEntity> findByStatusAndDataCriacaoBefore(StatusPagamento status, LocalDateTime limite);
}
