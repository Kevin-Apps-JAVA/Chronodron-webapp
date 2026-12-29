package com.app.chronodron.config.data;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.app.chronodron.shared.Roles.enums.RoleStatus;
import com.app.chronodron.shared.Roles.models.RolesEntity;
import com.app.chronodron.shared.Roles.repositories.RolesRepository;

@Order(1)
@Component
public class InitialRolesSeeder implements ApplicationRunner {
    private final RolesRepository roles;

    public InitialRolesSeeder(RolesRepository roles) {
        this.roles = roles;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        createIfMissing("SYSTEM_ADMIN");
        createIfMissing("COMPANY_ADMIN");
        createIfMissing("AUDIT");
    }

    private void createIfMissing(String name) {
        if (roles.existsByName(name)) {
            return;
        }

        RolesEntity role = new RolesEntity();
        role.setName(name);
        role.setStatus(RoleStatus.ACTIVE);
        roles.save(role);
    }
}