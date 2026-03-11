package com.acme.polizas.adapter.out.persistence;

import com.acme.polizas.adapter.out.persistence.entity.RiesgoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SpringDataRiesgoRepository extends JpaRepository<RiesgoEntity, Long> {
    List<RiesgoEntity> findByPolizaId(Long polizaId);
}
