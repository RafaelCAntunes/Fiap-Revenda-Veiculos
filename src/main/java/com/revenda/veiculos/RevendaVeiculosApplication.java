package com.revenda.veiculos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class RevendaVeiculosApplication {
    public static void main(String[] args) {
        SpringApplication.run(RevendaVeiculosApplication.class, args);
    }
}
