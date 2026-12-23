package br.com.datacross.config;


import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.brasil-api")
public record BrasilApiConfig(String baseUrl, String cnpjUrl) {
}
