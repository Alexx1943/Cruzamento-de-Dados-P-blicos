package br.com.datacross.service;

import br.com.datacross.config.PortalTranspaConfig;
import br.com.datacross.config.RestClientConfig;
import br.com.datacross.dto.GetPortalTransparenciaApi;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PortalTransparenciaService {

    private final PortalTranspaConfig portalTransparenciaRestClient;
    private final RestClientConfig portalTranspaConfig;

    public GetPortalTransparenciaApi findSancao(String cnpj) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get().uri(portalTransparenciaRestClient.base_url() + portalTransparenciaRestClient.cnep_url(), cnpj)
                .retrieve()
                .body(GetPortalTransparenciaApi.class);
    }

    public List<GetPortalTransparenciaApi> findCnpj(String cnpj) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(
                        portalTransparenciaRestClient.base_url()
                                + portalTransparenciaRestClient.cnep_url(),
                        cnpj
                )
                .retrieve()
                .body(
                        new ParameterizedTypeReference<
                                List<GetPortalTransparenciaApi>
                                >() {
                        }
                );
    }

}
