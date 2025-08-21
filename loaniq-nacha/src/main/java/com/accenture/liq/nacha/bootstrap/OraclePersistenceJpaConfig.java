package com.accenture.liq.nacha.bootstrap;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import com.accenture.loans.liq.db.config.OracleJpaConfig;

@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(entityManagerFactoryRef = "entityManagerFactory", transactionManagerRef = "transactionManager", basePackages = {
        // parent project
        "com.accenture.loans.liq.db.repository", "com.accenture.loans.liq.db.beans.entities.oracle",
        //local repository
        "com.accenture.liq.nacha.repository"
})
public class OraclePersistenceJpaConfig extends OracleJpaConfig {
    @Override
    protected String[] packagesToScan() {
        return readPackages(this);
    }
}
