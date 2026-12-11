package br.com.datacross.controller;


import br.com.datacross.dto.GetPortalTransparenciaApiCnep;
import br.com.datacross.dto.GetPortalTransparenciaApiCpf_Cnpj;
import br.com.datacross.dto.GetPortalTransparenciaApiLicitacao;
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
    public ResponseEntity<List<GetPortalTransparenciaApiCnep>> findCnpj(@PathVariable String cnpj) {

        var response = service.findCnpj(cnpj);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/contrato_com_governo/{cnpj}")
    public ResponseEntity<List<GetPortalTransparenciaApiCpf_Cnpj>> findContratoGoverno(@PathVariable String cnpj) {

        var response = service.findContratoGoverno(cnpj);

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
}
