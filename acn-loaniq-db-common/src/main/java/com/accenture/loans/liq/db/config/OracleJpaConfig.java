package com.accenture.loans.liq.db.config;

import java.beans.PropertyVetoException;
import java.lang.invoke.MethodHandles;
import java.util.Properties;

import javax.sql.DataSource;

import org.hibernate.jpa.HibernatePersistenceProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.orm.jpa.JpaTransactionManager;
import org.springframework.orm.jpa.LocalContainerEntityManagerFactoryBean;
import org.springframework.orm.jpa.vendor.HibernateJpaVendorAdapter;
import org.springframework.transaction.PlatformTransactionManager;

import com.accenture.loans.liq.db.service.LoanIQJdbcLoader;
import com.mchange.v2.c3p0.ComboPooledDataSource;

public abstract class OracleJpaConfig extends JpaConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private static final String PERSISTENCE_UNIT_NAME = "springJob";

    /**
     * The root package where the entity beans & jpa repositories are located
     */
    public static final String ROOT_PACKAGE = "com.accenture.liq";

    @Value("${persistence.liq.extended.properties}")
    private String liqExtendedProperties;
    @Value("${persistence.liq.jdbc.driver}")
    private String liqJdbcDriver;
    @Value("${persistence.liq.jdbc.url}")
    private String liqJdbcUrl;
    @Value("${persistence.liq.jdbc.username}")
    private String liqJdbcUser;
    @Value("${persistence.liq.jdbc.password}")
    private String liqJdbcPassword;

    @Value("${hibernate.c3p0.max_size}")
    private String CONN_POOL_MAX_SIZE;
    @Value("${hibernate.c3p0.min_size}")
    private String CONN_POOL_MIN_SIZE;
    @Value("${hibernate.c3p0.idle_test_period}")
    private String CONN_POOL_IDLE_PERIOD;

    @Bean
    public PlatformTransactionManager transactionManager(LocalContainerEntityManagerFactoryBean entityManagerFactory) {
        JpaTransactionManager transactionManager = new JpaTransactionManager();
        transactionManager.setEntityManagerFactory(entityManagerFactory.getObject());
        return transactionManager;
    }

    @Bean
    public LocalContainerEntityManagerFactoryBean entityManagerFactory(DataSource dataSource) {

        LOGGER.info("Setting up the entity manager factory...");

        final LocalContainerEntityManagerFactoryBean emf = new LocalContainerEntityManagerFactoryBean();
        emf.setDataSource(dataSource);

        emf.setPackagesToScan(packagesToScan());
        emf.setPersistenceUnitName(PERSISTENCE_UNIT_NAME);
        emf.setPersistenceProvider(new HibernatePersistenceProvider());
        emf.setJpaVendorAdapter(new HibernateJpaVendorAdapter());
        emf.setJpaProperties(extendedPersistenceProperties());
        LOGGER.info("The entity manager factory created successfully!");

        return emf;
    }

    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
        jdbcTemplate.setResultsMapCaseInsensitive(true);
        return jdbcTemplate;
    }

    @Bean
    public LoanIQJdbcLoader loanIQJdbcLoader(DataSource dataSource) {
        LoanIQJdbcLoader jdbcTemplate = new LoanIQJdbcLoader(dataSource);
        jdbcTemplate.setResultsMapCaseInsensitive(true);
        return jdbcTemplate;
    }

    private Properties extendedPersistenceProperties() {
        final Properties properties = new Properties();
// 	Used for Oracle 11
//        if (StringUtils.isNoneEmpty(liqExtendedProperties)) {
//            final String[] items = liqExtendedProperties.split(",");
//            for (String item : items) {
//                final String[] itemParts = item.split(":");
//                if (itemParts.length != 2) {
//                    throw new RuntimeException(
//                            "Cannot parse persistence extended property=[" + item + "]. Unexpected format!");
//                }
//                properties.setProperty(itemParts[0], itemParts[1]);
//            }
//        }

        LOGGER.debug("Extended persistence properties={}", properties);
        return properties;
    }

    // @Bean
    // public DataSource dataSource() {
    //
    // LOGGER.info("Setting up the liq datasource...");
    // final DriverManagerDataSource dataSource = new DriverManagerDataSource();
    // dataSource.setDriverClassName(liqJdbcDriver);
    // dataSource.setUrl(liqJdbcUrl);
    // dataSource.setUsername(liqJdbcUser);
    // dataSource.setPassword(liqJdbcPassword);
    // LOGGER.info("The liq datasource was created successfully to [{}]!",
    // liqJdbcDriver);
    //
    // return dataSource;
    // }

    @Bean(destroyMethod = "close")
    public ComboPooledDataSource dataSource() {

        ComboPooledDataSource dataSource = new ComboPooledDataSource("dataSourcePool");

        try {
            dataSource.setDriverClass(liqJdbcDriver);
        }
        catch (PropertyVetoException pve) {
            LOGGER.error("Cannot load datasource driver [{}]: [{}]", liqJdbcDriver, pve.getMessage());
            return null;
        }
        dataSource.setJdbcUrl(liqJdbcUrl);
        dataSource.setUser(liqJdbcUser);
        dataSource.setPassword(liqJdbcPassword);
        dataSource.setMinPoolSize(Integer.parseInt(CONN_POOL_MIN_SIZE));
        dataSource.setMaxPoolSize(Integer.parseInt(CONN_POOL_MAX_SIZE));
        dataSource.setMaxIdleTime(Integer.parseInt(CONN_POOL_IDLE_PERIOD));

        return dataSource;
    }
}
