package com.revenda.veiculos.infra.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataVendaRepository extends JpaRepository<VendaEntity, Long> {}
