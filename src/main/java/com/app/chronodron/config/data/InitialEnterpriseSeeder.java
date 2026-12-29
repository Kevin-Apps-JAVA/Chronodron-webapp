package com.app.chronodron.config.data;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.app.chronodron.shared.Enterprises.models.EnterprisesEntity;
import com.app.chronodron.shared.Enterprises.repositories.EnterprisesRepository;

@Component
@Order(2)
public class InitialEnterpriseSeeder implements ApplicationRunner {
    private final EnterprisesRepository enterprises;

    public InitialEnterpriseSeeder(EnterprisesRepository enterprises) {
        this.enterprises = enterprises;
    }

    @Override
    @Transactional
    public void run(ApplicationArguments args) {
        if (enterprises.count() > 0) {
            return;
        }

        EnterprisesEntity rootEnterprise = new EnterprisesEntity();
        rootEnterprise.setName("Root");
        rootEnterprise.setLatitude(0.0f);
        rootEnterprise.setLongitude(0.0f);
        rootEnterprise.setValidRay(0.0f);
        rootEnterprise.setLogoUrl("");

        enterprises.save(rootEnterprise);
    }
}