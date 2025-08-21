package com.accenture.loans.liq.db.config;

import java.lang.annotation.Annotation;
import java.lang.invoke.MethodHandles;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

public abstract class JpaConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    protected String[] readPackages(JpaConfig extendedClass) {
        String[] packages = {};

        Annotation[] annotations = extendedClass.getClass().getAnnotations();

        for (Annotation annotation : annotations) {
            if (annotation instanceof EnableJpaRepositories) {
                EnableJpaRepositories myAnnotation = (EnableJpaRepositories) annotation;
                packages = myAnnotation.basePackages();
            }
        }

        LOGGER.debug("Scanned packages: [{}]", String.join(",", packages));

        return packages;
    }

    protected abstract String[] packagesToScan();
}
