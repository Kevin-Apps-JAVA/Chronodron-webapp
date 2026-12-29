package com.app.chronodron.config.data;

import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.dao.DataAccessException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.app.chronodron.shared.Enterprises.repositories.EnterprisesRepository;
import com.app.chronodron.shared.Roles.models.RolesEntity;
import com.app.chronodron.shared.Roles.repositories.RolesRepository;
import com.app.chronodron.shared.Users.enums.UserStatus;
import com.app.chronodron.shared.Users.models.UsersEntity;
import com.app.chronodron.shared.Users.repositories.UsersRepository;
import com.app.chronodron.shared.UsersRoles.enums.UsersRolesStatus;
import com.app.chronodron.shared.UsersRoles.models.UsersRolesEntity;
import com.app.chronodron.shared.UsersRoles.repositories.UsersRolesRepository;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Component
@Order(3)
public class InitialRootUserSeeder implements ApplicationRunner {

    private static final Logger log = LoggerFactory.getLogger(InitialRootUserSeeder.class);

    private static final String ROOT_CPF = "00000000000";

    private final UsersRepository users;
    private final RolesRepository roles;
    private final UsersRolesRepository userRoles;
    private final EnterprisesRepository enterprises;
    private final PasswordEncoder passwordEncoder;
    private final SecureRandom secureRandom = new SecureRandom();

    public InitialRootUserSeeder(
            UsersRepository users,
            RolesRepository roles,
            UsersRolesRepository userRoles,
            EnterprisesRepository enterprises,
            PasswordEncoder passwordEncoder) {
        this.users = users;
        this.roles = roles;
        this.userRoles = userRoles;
        this.enterprises = enterprises;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        log.info("event:user_root_creation_attempt ocurredAt:{}",
                Instant.now());
        RolesEntity systemAdmin = roles.findByName("SYSTEM_ADMIN")
                .orElseThrow(() -> new IllegalStateException(
                        "A role SYSTEM_ADMIN não foi criada pelo InitialRolesSeeder."));

        var existingUser = users.findByCpf(ROOT_CPF);

        if (existingUser.isPresent()) {
            UsersEntity root = existingUser.get();

            if (userRoles.findByUser_IdAndRole_Id(root.getId(), systemAdmin.getId()).isEmpty()) {
                throw new IllegalStateException(
                        "O identificador reservado do root já pertence a outro usuário.");
            }

            activateSystemAdminLink(root, systemAdmin);
            log.warn(
                    "event:user_root_creation_failed cause:{} ocurredAt:{}",
                    "user already exists",
                    Instant.now());
            return;
        }

        var enterprise = enterprises.findFirstByOrderByIdAsc()
                .orElseThrow(() -> new IllegalStateException(
                        "Cadastre uma empresa antes de criar o usuário root."));

        String initialPassword = generatePassword();

        UsersEntity root = new UsersEntity();
        root.setName("root");
        root.setCpf(ROOT_CPF);
        root.setPassword(passwordEncoder.encode(initialPassword));
        root.setStatus(UserStatus.ACTIVE);
        root.setEnterprise(enterprise);
        try {

            root = users.save(root);
            log.info(
                    "event:user_root_creation_registry_success userId:{} ocurredAt:{}",
                    root.getId(),
                    Instant.now());
            activateSystemAdminLink(root, systemAdmin);
        } catch (DataAccessException issue) {
            log.error(
                    "event:user_root_creation_failed cause:{} ocurredAt:{}",
                    issue.getClass().getSimpleName(),
                    Instant.now());
        }
    }

    private void activateSystemAdminLink(UsersEntity user, RolesEntity role) {
        log.info(
                "event:user_root_creation_link_role_attempt ocurredAt:{}",
                Instant.now());
        UsersRolesEntity link = userRoles
                .findByUser_IdAndRole_Id(user.getId(), role.getId())
                .orElseGet(UsersRolesEntity::new);

        link.setUser(user);
        link.setRole(role);
        link.setStatus(UsersRolesStatus.ACTIVE);
        userRoles.save(link);
    }

    private String generatePassword() {
        byte[] bytes = new byte[24];
        secureRandom.nextBytes(bytes);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(bytes);
    }
}