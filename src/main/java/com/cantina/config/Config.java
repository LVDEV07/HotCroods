package com.cantina.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;


@Configuration
public class Config {
    @Bean
    CommandLineRunner limpar(JdbcTemplate jdbc) {
        return args -> {
            jdbc.execute("DELETE FROM pedido_produtos");
            jdbc.execute("DELETE FROM pedido");
            System.out.println(">>> Pedidos apagados");
        };
    }
}
