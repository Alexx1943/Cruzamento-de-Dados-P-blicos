package br.com.datacross.service;

import br.com.datacross.config.PortalTranspaConfig;
import br.com.datacross.config.RestClientConfig;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCnep;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiContrato;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCpf_Cnpj;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiLicitacao;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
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

    public List<GetPortalTransparenciaApiContrato> findContrato(
            String dataInicial,
            String dataFinal,
            String codigoOrgao,
            Integer pagina) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(portalTransparenciaRestClient.contratosUrl())
                        .queryParam("dataInicial", dataInicial)
                        .queryParam("dataFinal", dataFinal)
                        .queryParam("codigoOrgao", codigoOrgao)
                        .queryParam("pagina", pagina)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiContrato>>() {
                });
    }

    public List<GetPortalTransparenciaApiContrato> findTodosContratos(
            String dataInicial,
            String dataFinal,
            String codigoOrgao) {

        List<GetPortalTransparenciaApiContrato> todos = new ArrayList<>();
        int pagina = 1;
        final int maxPaginas = 200; // trava de segurança

        while (pagina <= maxPaginas) {
            var resultado = findContrato(dataInicial, dataFinal, codigoOrgao, pagina);

            if (resultado == null || resultado.isEmpty()) {
                break;
            }

            todos.addAll(resultado);
            pagina++;
        }

        return todos;
    }


}
