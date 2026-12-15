package br.com.datacross.controller;


import br.com.datacross.dto.portalTrasparencia.*;
import br.com.datacross.service.PortalTransparenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transparencias")
public class PortaltransparenciaController {

    private final PortalTransparenciaService service;

    @GetMapping("{cnpj}")
    public ResponseEntity<List<GetPortalTransparenciaApiCnep>> findCnep(@PathVariable String cnpj) {

        var response = service.findCnep(cnpj);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/contrato_com_governo/{cnpj}")
    public ResponseEntity<List<GetPortalTransparenciaApiCpf_Cnpj>> findContratoGoverno(@PathVariable String cnpj) {

        var response = service.findCpf_Cnpj(cnpj);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/licitacoes")
    public ResponseEntity<List<GetPortalTransparenciaApiLicitacao>> findLicitacoes(
            @RequestParam String codigoOrgao,
            @RequestParam Integer pagina,
            @RequestParam String dataInicial,
            @RequestParam String dataFinal) {

        var response = service.findLicitacao(codigoOrgao, pagina, dataInicial, dataFinal);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/contratos")
    public ResponseEntity<List<GetPortalTransparenciaApiContrato>> findContrato(

            @RequestParam String dataInicial,
            @RequestParam String dataFinal,
            @RequestParam String codigoOrgao,
            @RequestParam Integer pagina) {

        var response = service.findContrato(dataInicial, dataFinal, codigoOrgao, pagina);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/contratos/todos")
    public ResponseEntity<List<GetPortalTransparenciaApiContrato>> findTodosContratos(
            @RequestParam String dataInicial,
            @RequestParam String dataFinal,
            @RequestParam String codigoOrgao) {

        var response = service.findTodosContratos(dataInicial, dataFinal, codigoOrgao);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/cies")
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

    @GetMapping("/findAcordosLeniencia")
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
