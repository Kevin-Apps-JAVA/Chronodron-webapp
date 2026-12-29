package com.app.chronodron.shared.Roles.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.chronodron.shared.Roles.models.RolesEntity;

public interface RolesRepository extends JpaRepository<RolesEntity, Long> {

    boolean existsByName(String name);

    Optional<RolesEntity> findByName(String name);

}
