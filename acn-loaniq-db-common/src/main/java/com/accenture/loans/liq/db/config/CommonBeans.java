package com.accenture.loans.liq.db.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

@Component
public class CommonBeans {
    @Value("${app.batch.threads}")
    private int THREADS;

    @Bean
    public ThreadPoolTaskExecutor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(THREADS);
        executor.setMaxPoolSize(THREADS * 2);
        executor.setQueueCapacity(THREADS * 2);
        executor.setThreadNamePrefix("taskExecutorThread");
        return executor;
    }
}
