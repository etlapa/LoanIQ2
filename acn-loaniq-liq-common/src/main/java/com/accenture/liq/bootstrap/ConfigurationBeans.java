package com.accenture.liq.bootstrap;

import java.io.IOException;

import org.dozer.spring.DozerBeanMapperFactoryBean;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.Resource;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.stereotype.Component;

import com.accenture.liq.utils.LoanIQScriptLoader;

@Component
public class ConfigurationBeans {
	
    @Bean
    public DozerBeanMapperFactoryBean configDozer() throws IOException {
        DozerBeanMapperFactoryBean mapper = new DozerBeanMapperFactoryBean();
        Resource[] resources = new PathMatchingResourcePatternResolver()
                .getResources("classpath*:mappings/**mapping.xml");
        mapper.setMappingFiles(resources);
        return mapper;
    }

    /**
     * Adds xq & sql scripts
     */
    @Bean
    public LoanIQScriptLoader configLXqScripts() throws IOException {
        LoanIQScriptLoader mapper = new LoanIQScriptLoader();
        Resource[] resources = new PathMatchingResourcePatternResolver().getResources("classpath*:?q*/*.?q*");
        mapper.setMappingFiles(resources);
        return mapper;
    }
}
