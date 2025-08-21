package com.accenture.liq.indices;

import static com.accenture.liq.constants.Constants.ROOT_PACKAGE;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

import com.accenture.liq.indices.business.IndicesNewUpdate;

@SpringBootApplication
@ComponentScan(basePackages = { ROOT_PACKAGE })
public class App implements CommandLineRunner {
    @Autowired
    private IndicesNewUpdate indicesNewUpdate;

    public void run(String... args) throws Exception {
        indicesNewUpdate.insertNewIndices();
    }

    public static void main(String... args) {
        SpringApplication app = new SpringApplication(App.class);
        app.run();
    }

}
