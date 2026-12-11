package br.com.datacross.service;

import br.com.datacross.config.PortalTranspaConfig;
import br.com.datacross.config.RestClientConfig;
import br.com.datacross.dto.GetPortalTransparenciaApiCnep;
import br.com.datacross.dto.GetPortalTransparenciaApiCpf_Cnpj;
import br.com.datacross.dto.GetPortalTransparenciaApiLicitacao;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortalTransparenciaService {

    private final PortalTranspaConfig portalTransparenciaRestClient;
    private final RestClientConfig portalTranspaConfig;


    public List<GetPortalTransparenciaApiCnep> findCnpj(String cnpj) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(portalTransparenciaRestClient.cnepUrl(), cnpj)
                .retrieve()
                .body(
                        new ParameterizedTypeReference<
                                List<GetPortalTransparenciaApiCnep>
                                >() {
                        }
                );
    }

    public List<GetPortalTransparenciaApiCpf_Cnpj> findContratoGoverno(String cnpj) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(portalTransparenciaRestClient.cpfCnpjUrl())
                        .queryParam("cpfCnpj", cnpj)
                        .queryParam("pagina", 1)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiCpf_Cnpj>>() {
                });
    }

    public List<GetPortalTransparenciaApiLicitacao> findLicitacao(
            String codigoOrgao,
            Integer pagina,
            String dataInicial,
            String dataFinal) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(portalTransparenciaRestClient.licitacoesUrl())
                        .queryParam("codigoOrgao", codigoOrgao)
                        .queryParam("pagina", pagina)
                        .queryParam("dataInicial", dataInicial)
                        .queryParam("dataFinal", dataFinal)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiLicitacao>>() {
                });
    }

}
