package br.com.datacross.controller;


import br.com.datacross.dto.portalTrasparencia.*;
import br.com.datacross.service.PortalTransparenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transparencias")
@Tag(name = "Portal de transparências API", description = "Acesso a dados públicos do Portal da transparência")
public class PortaltransparenciaController {

    private final PortalTransparenciaService service;

    @Operation(summary = "Busca pelo CNPJ", description = "Este endpoint busca os contratos que o CPNJ pesquisado tem com o governo federal")
    @GetMapping(value = "{cnpj}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<GetPortalTransparenciaApiCnep>> findCnep(@PathVariable String cnpj) {

        var response = service.findCnep(cnpj);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/contrato_com_governo/{cnpj}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<GetPortalTransparenciaApiCpf_Cnpj>> findContratoGoverno(@PathVariable String cnpj) {

        var response = service.findCpf_Cnpj(cnpj);

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Busca por licitações",
            description = "Este endpoint busca as licitações realizadas pelo órgão público informado, considerando o período especificado e a página dos resultados."
    )
    @GetMapping(value = "/licitacoes", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<GetPortalTransparenciaApiLicitacao>> findLicitacoes(
            @RequestParam String codigoOrgao,
            @RequestParam Integer pagina,
            @RequestParam String dataInicial,
            @RequestParam String dataFinal) {

        var response = service.findLicitacao(codigoOrgao, pagina, dataInicial, dataFinal);

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Busca por contratos públicos",
            description = "Este endpoint busca os contratos firmados pelo órgão público informado com o governo federal, considerando o período especificado e a página dos resultados."
    )
    @GetMapping(value = "/contratos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<GetPortalTransparenciaApiContrato>> findContrato(

            @RequestParam String dataInicial,
            @RequestParam String dataFinal,
            @RequestParam String codigoOrgao,
            @RequestParam Integer pagina) {

        var response = service.findContrato(dataInicial, dataFinal, codigoOrgao, pagina);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/contratos/todos", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<GetPortalTransparenciaApiContrato>> findTodosContratos(
            @RequestParam String dataInicial,
            @RequestParam String dataFinal,
            @RequestParam String codigoOrgao) {

        var response = service.findTodosContratos(dataInicial, dataFinal, codigoOrgao);

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Busca por todos os contratos públicos",
            description = "Este endpoint busca todos os contratos firmados pelo órgão público informado com o governo federal, considerando o período especificado."
    )
    @GetMapping(value = "/cies", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<GetPortalTransparenciaApiCeis>> findCies(
            @RequestParam String cnpj,
            @RequestParam String nomeSancionado,
            @RequestParam String orgaoSancionador,
            @RequestParam String dataInicialSancao,
            @RequestParam String dataFinalSancao,
            @RequestParam Integer pagina) {

        var response = service.findCeis(
                cnpj,
                nomeSancionado,
                orgaoSancionador,
                dataInicialSancao,
                dataFinalSancao,
                pagina);

        return ResponseEntity.ok(response);
    }

    @Operation(
            summary = "Busca por acordos de leniência",
            description = "Este endpoint busca os acordos de leniência registrados no governo federal, permitindo filtrar por CNPJ ou nome do sancionado, situação do acordo e período da sanção, além de possibilitar a paginação dos resultados."
    )
    @GetMapping(value = "/findAcordosLeniencia", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<GetPortalTransparenciaApiAcordosLeniencia>> findAcordosLeniencia(
            @RequestParam String cnpjSancionado,
            @RequestParam String nomeSancionado,
            @RequestParam String situacao,
            @RequestParam String dataInicialSancao,
            @RequestParam String dataFinalSancao,
            @RequestParam Integer pagina
    ) {

        var response = service.findAcordosLeniencia(
                cnpjSancionado,
                nomeSancionado,
                situacao,
                dataInicialSancao,
                dataFinalSancao,
                pagina);

        return ResponseEntity.ok(response);
    }

}
