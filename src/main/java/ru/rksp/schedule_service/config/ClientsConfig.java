package ru.rksp.schedule_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class ClientsConfig {

    @Bean
    RestClient dataClient(@Value("${app.dataService.baseUrl}") String baseUrl) {
        return RestClient.builder().baseUrl(baseUrl).build();
    }

    @Bean
    RestClient reportClient(@Value("${app.reportService.baseUrl}") String baseUrl) {
        return RestClient.builder().baseUrl(baseUrl).build();
    }
}
