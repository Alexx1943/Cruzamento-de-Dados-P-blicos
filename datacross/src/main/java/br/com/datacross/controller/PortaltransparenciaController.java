package br.com.datacross.controller;


import br.com.datacross.controller.docs.PortalTransparenciaDoc;
import br.com.datacross.dto.portalTrasparencia.*;
import br.com.datacross.service.PortalTransparenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transparencias")
public class PortaltransparenciaController implements PortalTransparenciaDoc {

    private final PortalTransparenciaService service;


    @GetMapping(value = "{cnpj}")
    public ResponseEntity<List<GetPortalTransparenciaApiCnep>> findCnep(@PathVariable String cnpj) {

        var response = service.findCnep(cnpj);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/contrato_com_governo/{cnpj}")
    public ResponseEntity<List<GetPortalTransparenciaApiCpf_Cnpj>> findContratoGoverno(@PathVariable String cnpj) {

        var response = service.findCpf_Cnpj(cnpj);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/licitacoes")
    public ResponseEntity<List<GetPortalTransparenciaApiLicitacao>> findLicitacoes(
            @RequestParam String codigoOrgao,
            @RequestParam Integer pagina,
            @RequestParam String dataInicial,
            @RequestParam String dataFinal) {

        var response = service.findLicitacao(codigoOrgao, pagina, dataInicial, dataFinal);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/contratos")
    public ResponseEntity<List<GetPortalTransparenciaApiContrato>> findContrato(

            @RequestParam String dataInicial,
            @RequestParam String dataFinal,
            @RequestParam String codigoOrgao,
            @RequestParam Integer pagina) {

        var response = service.findContrato(dataInicial, dataFinal, codigoOrgao, pagina);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/contratos/todos")
    public ResponseEntity<List<GetPortalTransparenciaApiContrato>> findTodosContratos(
            @RequestParam String dataInicial,
            @RequestParam String dataFinal,
            @RequestParam String codigoOrgao) {

        var response = service.findTodosContratos(dataInicial, dataFinal, codigoOrgao);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/cies")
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

    @GetMapping(value = "/findAcordosLeniencia")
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
