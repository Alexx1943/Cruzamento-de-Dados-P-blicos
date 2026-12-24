package br.com.datacross.service;

import br.com.datacross.config.PortalTranspaConfig;
import br.com.datacross.config.RestClientConfig;
import br.com.datacross.dto.portalTrasparencia.*;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PortalTransparenciaService {

    private final PortalTranspaConfig portalTransparenciaRestClient;
    private final RestClientConfig portalTranspaConfig;


    public List<GetPortalTransparenciaApiCnep> findCnep(String cnpj) {

        List<GetPortalTransparenciaApiCnep> todos = new ArrayList<>();

        for (Integer pagina : todasPaginas(3)) {

            var resultado = portalTranspaConfig.portalTransparenciaRestClient()
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .path(portalTransparenciaRestClient.cnepUrl())
                            .queryParam("codigoSancionado", cnpj)
                            .queryParam("pagina", pagina)
                            .build())
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiCnep>>() {
                    });

            todos.addAll(resultado);
        }

        return todos;
    }

    public List<GetPortalTransparenciaApiCpf_Cnpj> findCpf_Cnpj(String cnpj, Integer paginas) {

        List<GetPortalTransparenciaApiCpf_Cnpj> todos = new ArrayList<>();

        for (Integer pagina : todasPaginas(paginas)) {

            var resultado = portalTranspaConfig.portalTransparenciaRestClient()
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .path(portalTransparenciaRestClient.cpfCnpjUrl())
                            .queryParam("cpfCnpj", cnpj)
                            .queryParam("pagina", pagina)
                            .build())
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiCpf_Cnpj>>() {
                    });


            todos.addAll(resultado);
        }

        return todos;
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

        for (int pagina = 1; pagina <= 200; pagina++) {

            var resultado = findContrato(dataInicial, dataFinal, codigoOrgao, pagina);

            if (resultado == null || resultado.isEmpty()) {
                return todos;
            }

            todos.addAll(resultado);
        }

        throw new IllegalStateException("Mais de 200 páginas: reduza o período");
    }

    public List<GetPortalTransparenciaApiCeis> findCeis(
            String cnpj,
            String nomeSancionado,
            String orgaoSancionador,
            String dataInicialSancao,
            String dataFinalSancao) {

        List<GetPortalTransparenciaApiCeis> todos = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {

            final int pagina = i;




            var resultado = portalTranspaConfig.portalTransparenciaRestClient()
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .path(portalTransparenciaRestClient.ceisUrl())
                            .queryParamIfPresent("codigoSancionado", Optional.ofNullable(cnpj))
                            .queryParamIfPresent("nomeSancionado", Optional.ofNullable(nomeSancionado))
                            .queryParamIfPresent("orgaoSancionador", Optional.ofNullable(orgaoSancionador))
                            .queryParamIfPresent("dataInicialSancao", Optional.ofNullable(dataInicialSancao))
                            .queryParamIfPresent("dataFinalSancao", Optional.ofNullable(dataFinalSancao))
                            .queryParam("pagina", pagina)
                            .build())
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiCeis>>() {
                    });

            if (resultado == null || resultado.isEmpty()) {
                return todos;
            }

            todos.addAll(resultado);
        }

        throw new IllegalStateException("Mais de " + 20 + " páginas: use um filtro");
    }

    public List<GetPortalTransparenciaApiAcordosLeniencia> findAcordosLeniencia(
            String cnpjSancionado,
            String nomeSancionado,
            String situacao,
            String dataInicialSancao,
            String dataFinalSancao,
            Integer pagina) {

        return portalTranspaConfig.portalTransparenciaRestClient()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(portalTransparenciaRestClient.acordosLenienciaUrl())
                        .queryParamIfPresent("cnpjSancionado", Optional.ofNullable(cnpjSancionado))
                        .queryParamIfPresent("nomeSancionado", Optional.ofNullable(nomeSancionado))
                        .queryParamIfPresent("situacao", Optional.ofNullable(situacao))
                        .queryParamIfPresent("dataInicialSancao", Optional.ofNullable(dataInicialSancao))
                        .queryParamIfPresent("dataFinalSancao", Optional.ofNullable(dataFinalSancao))
                        .queryParam("pagina", pagina)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiAcordosLeniencia>>() {
                });
    }

    private static List<Integer> todasPaginas(int pagina) {

        List<Integer> paginas = new ArrayList<>();

        for (int i = 1; i <= pagina; i++) {
            paginas.add(i);
        }

        return paginas;
    }


}
