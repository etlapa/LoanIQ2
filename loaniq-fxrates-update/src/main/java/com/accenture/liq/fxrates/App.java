package com.accenture.liq.fxrates;

import static com.accenture.liq.constants.Constants.ROOT_PACKAGE;

import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@EnableBatchProcessing
@ComponentScan(basePackages = { ROOT_PACKAGE })
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }
}
