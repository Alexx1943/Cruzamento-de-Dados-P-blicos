package br.com.datacross.controller;


import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiAcordosLeniencia;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCeis;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCnep;
import br.com.datacross.dto.portalTrasparencia.GetPortalTransparenciaApiCpf_Cnpj;
import br.com.datacross.service.PortalTransparenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transparencias")
public class PortaltransparenciaController {

    private final PortalTransparenciaService service;


    @GetMapping(value = "/findCnep")
    public ResponseEntity<List<GetPortalTransparenciaApiCnep>> findCnep(
            @RequestParam String cnpj,
            @RequestParam Integer paginas) {

        var response = service.findCnep(cnpj, paginas);

        return ResponseEntity.ok(response);
    }

    @GetMapping(value = "/findCpf_Cnpj")
    public ResponseEntity<List<GetPortalTransparenciaApiCpf_Cnpj>> findCpf_Cnpj(
            @RequestParam String cnpj,
            @RequestParam Integer paginas) {

        var response = service.findCpf_Cnpj(cnpj, paginas);

        return ResponseEntity.ok(response);
    }


    @GetMapping(value = "/cies")
    public ResponseEntity<List<GetPortalTransparenciaApiCeis>> findCies(
            @RequestParam String cnpj,
            @RequestParam(required = false) String nomeSancionado,
            @RequestParam(required = false) String orgaoSancionador,
            @RequestParam(required = false) String dataInicialSancao,
            @RequestParam(required = false) String dataFinalSancao,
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
            @RequestParam(required = false) String nomeSancionado,
            @RequestParam(required = false) String situacao,
            @RequestParam(required = false) String dataInicialSancao,
            @RequestParam(required = false) String dataFinalSancao,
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
