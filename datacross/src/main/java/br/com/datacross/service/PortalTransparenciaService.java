package br.com.datacross.service;

import br.com.datacross.config.PortalTranspaConfig;
import br.com.datacross.config.RestClientConfig;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiAcordosLeniencia;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCeis;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCnep;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCpf_Cnpj;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PortalTransparenciaService {

    private final PortalTranspaConfig portalTransparenciaRestClient;
    private final RestClientConfig portalTranspaConfig;


    public List<GetPortalTransparenciaApiCnep> findCnep(String cnpj, Integer paginas) {

        List<GetPortalTransparenciaApiCnep> todos = new ArrayList<>();

        for (Integer pagina : todasPaginas(paginas)) {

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


    public List<GetPortalTransparenciaApiCeis> findCeis(
            String cnpj,
            String nomeSancionado,
            String orgaoSancionador,
            String dataInicialSancao,
            String dataFinalSancao,
            Integer paginas) {

        List<GetPortalTransparenciaApiCeis> todos = new ArrayList<>();

        for (Integer pagina : todasPaginas(paginas)) {

            List<GetPortalTransparenciaApiCeis> resultado = portalTranspaConfig.portalTransparenciaRestClient()
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .path(portalTransparenciaRestClient.ceisUrl())
                            .queryParam("codigoSancionado", cnpj)
                            .queryParamIfPresent("nomeSancionado", Optional.ofNullable(nomeSancionado))
                            .queryParamIfPresent("orgaoSancionador", Optional.ofNullable(orgaoSancionador))
                            .queryParamIfPresent("dataInicialSancao", Optional.ofNullable(dataInicialSancao))
                            .queryParamIfPresent("dataFinalSancao", Optional.ofNullable(dataFinalSancao))
                            .queryParam("pagina", pagina)
                            .queryParam("pagina", pagina)
                            .build())
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiCeis>>() {
                    });

            todos.addAll(resultado);
        }

        return todos;
    }

    public List<GetPortalTransparenciaApiAcordosLeniencia> findAcordosLeniencia(
            String cnpjSancionado,
            String nomeSancionado,
            String situacao,
            String dataInicialSancao,
            String dataFinalSancao,
            Integer paginas) {

        List<GetPortalTransparenciaApiAcordosLeniencia> todos = new ArrayList<>();

        for (Integer pagina : todasPaginas(paginas)) {

            var resultado = portalTranspaConfig.portalTransparenciaRestClient()
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .path(portalTransparenciaRestClient.acordosLenienciaUrl())
                            .queryParam("cnpjSancionado", cnpjSancionado)
                            .queryParamIfPresent("nomeSancionado", Optional.ofNullable(nomeSancionado))
                            .queryParamIfPresent("situacao", Optional.ofNullable(situacao))
                            .queryParamIfPresent("dataInicialSancao", Optional.ofNullable(dataInicialSancao))
                            .queryParamIfPresent("dataFinalSancao", Optional.ofNullable(dataFinalSancao))
                            .queryParam("pagina", pagina)
                            .build())
                    .retrieve()
                    .body(new ParameterizedTypeReference<List<GetPortalTransparenciaApiAcordosLeniencia>>() {
                    });


            todos.addAll(resultado);
        }

        return todos;
    }

    private static List<Integer> todasPaginas(int pagina) {

        List<Integer> paginas = new ArrayList<>();

        for (int i = 1; i <= pagina; i++) {
            paginas.add(i);
        }

        return paginas;
    }


}
