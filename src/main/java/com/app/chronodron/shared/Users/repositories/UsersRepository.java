package com.app.chronodron.shared.Users.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.chronodron.shared.Users.models.UsersEntity;

public interface UsersRepository extends JpaRepository<UsersEntity, Long> {

    Optional<UsersEntity> findByCpf(String cpf);

}
