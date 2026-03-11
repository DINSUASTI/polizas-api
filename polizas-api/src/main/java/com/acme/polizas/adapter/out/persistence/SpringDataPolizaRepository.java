package com.acme.polizas.adapter.out.persistence;

import com.acme.polizas.adapter.out.persistence.entity.PolizaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SpringDataPolizaRepository extends JpaRepository<PolizaEntity, Long> {
}
