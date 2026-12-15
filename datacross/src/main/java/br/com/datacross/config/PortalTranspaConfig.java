package br.com.datacross.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "api.portal-transparencia")
public record PortalTranspaConfig(
        String baseUrl,
        String token,

        String cnepUrl,
        String ceisUrl,
        String cepimUrl,
        String cpfCnpjUrl,
        String licitacoesUrl,
        String contratosUrl,
        String orgaosSiafiUrl,
        String renunciasValorUrl,
        String pessoaJuridicaUrl,
        String acordosLenienciaUrl,
        String renunciasFiscaisEmoresasImunesIsentasUrl,
        String renunciasFiscaisEmpresasHabilitadasBeneficiosFiscaisUrl) {
}
