package br.com.datacross.config;


import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
@RequiredArgsConstructor
public class RestClientConfig {

    private final BrasilApiConfig brasilApiConfig;
    private final PortalTranspaConfig portalTranspaConfig;

    @Bean(name = "brasilApiRestClient")
    public RestClient.Builder brasilApiRestClient() {

        return RestClient.builder().baseUrl(brasilApiConfig.base_url() + brasilApiConfig.cnpj());
    }

    @Bean(name = "portalTransparenciaRestClient")
    public RestClient portalTransparenciaRestClient() {

        return RestClient.builder()
                .baseUrl(portalTranspaConfig.base_url())
                .defaultHeader("chave-api-dados", portalTranspaConfig.token())
                .build();
    }
}
