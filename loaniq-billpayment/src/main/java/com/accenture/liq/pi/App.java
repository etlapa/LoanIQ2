package com.accenture.liq.pi;

import static com.accenture.liq.constants.Constants.ROOT_PACKAGE;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = { ROOT_PACKAGE })
public class App {

    public static void main(String... args) {
        SpringApplication.run(App.class, args);
    }

}
