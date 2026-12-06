package br.com.datacross.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.portal-transparencia")
public record PortalTranspaConfig(
        String base_url,
        String cnep_url,
        String cepim_url,
        String token) {
}
