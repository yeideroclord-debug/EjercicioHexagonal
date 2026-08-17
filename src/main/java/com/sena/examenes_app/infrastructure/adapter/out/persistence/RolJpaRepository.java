package com.sena.examenes_app.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolJpaRepository
        extends JpaRepository<RolEntity, Long> {

    Optional<RolEntity> findByNombreIgnoreCase(String nombre);
}