package br.com.datacross.controller;


import br.com.datacross.dto.GetPortalTransparenciaApi;
import br.com.datacross.service.PortalTransparenciaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transparencias")
public class PortaltransparenciaController {

    private final PortalTransparenciaService service;

    @GetMapping("{cnpj}")
    public ResponseEntity<List<GetPortalTransparenciaApi>> findCnpj(@PathVariable String cnpj) {

        List<GetPortalTransparenciaApi> response = service.findCnpj(cnpj);

        return ResponseEntity.ok(response);
    }
}
