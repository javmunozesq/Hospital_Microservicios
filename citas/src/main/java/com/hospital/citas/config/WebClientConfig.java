package com.hospital.citas.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient pacientesWebClient(@Value("${hospital.pacientes.base-url}") String baseUrl) {
        return WebClient.builder().baseUrl(baseUrl).build();
    }

    @Bean
    public WebClient medicosWebClient(@Value("${hospital.medicos.base-url}") String baseUrl) {
        return WebClient.builder().baseUrl(baseUrl).build();
    }
}