package br.com.datacross.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.portal-transparencia")
public record PortalTranspaConfig(
        String baseUrl,
        String cnepUrl,
        String cepimUrl,
        String cpfCnpjUrl,
        String licitacoesUrl,
        String token) {
}
