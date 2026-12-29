package com.app.chronodron.shared.Enterprises.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.chronodron.shared.Enterprises.models.EnterprisesEntity;

public interface EnterprisesRepository extends JpaRepository<EnterprisesEntity, Long> {
    Optional<EnterprisesEntity> findFirstByOrderByIdAsc();
}