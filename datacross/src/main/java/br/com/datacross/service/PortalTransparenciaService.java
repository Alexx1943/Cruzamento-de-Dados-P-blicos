package br.com.datacross.service;

import br.com.datacross.config.PortalTranspaConfig;
import br.com.datacross.config.RestClientConfig;
import br.com.datacross.dto.portalTrasparencia.*;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class PortalTransparenciaService {

    private final PortalTranspaConfig portalTransparenciaRestClient;
    private final RestClientConfig portalTranspaConfig;


    public List<GetPortalTransparenciaApiCnep> findCnep(String cnpj) {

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

    public List<GetPortalTransparenciaApiCpf_Cnpj> findCpf_Cnpj(String cnpj) {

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

    public List<GetPortalTransparenciaApiCeis> findCeis(
            String cnpj,
            String nomeSancionado,
            String orgaoSancionador,
            String dataInicialSancao,
            String dataFinalSancao,
            Integer pagina) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(uriBuilder -> uriBuilder.path(portalTransparenciaRestClient.ceisUrl())
                        .queryParam("CNPJ: ", cnpj)
                        .queryParam("Nome sancionado: ", nomeSancionado)
                        .queryParam("Orgao sancionador: ", orgaoSancionador)
                        .queryParam("Data inicial sanção: ", dataInicialSancao)
                        .queryParam("Data final sanção: ", dataFinalSancao)
                        .queryParam("Página", pagina)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiCeis>>() {
                });
    }

    public List<GetPortalTransparenciaApiAcordosLeniencia> findAcordosLeniencia(
            String cnpjSancionado,
            String nomeSancionado,
            String situacao,
            String dataInicialSancao,
            String dataFinalSancao,
            Integer pagina
    ) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(portalTransparenciaRestClient.acordosLenienciaUrl())
                        .queryParam("cnpjSancionado", cnpjSancionado)
                        .queryParam("nomeSancionado", nomeSancionado)
                        .queryParam("situacao", situacao)
                        .queryParam("dataInicialSancao", dataInicialSancao)
                        .queryParam("dataFinalSancao", dataFinalSancao)
                        .queryParam("pagina", pagina)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiAcordosLeniencia>>() {
                });
    }



}
