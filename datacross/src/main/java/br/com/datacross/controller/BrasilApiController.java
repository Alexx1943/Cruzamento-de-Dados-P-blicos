package br.com.datacross.controller;

import br.com.datacross.dto.GetBrasilApiCnpj;
import br.com.datacross.service.BrasilApiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("brasilApis")
@RequiredArgsConstructor
public class BrasilApiController {

    private final BrasilApiService service;

    @GetMapping("/{cnpj}")
    public GetBrasilApiCnpj findCnpj(@PathVariable String cnpj) {

        return service.fingCnpj(cnpj);
    }
}
