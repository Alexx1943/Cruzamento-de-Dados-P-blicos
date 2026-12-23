package br.com.datacross.service;

import br.com.datacross.config.BrasilApiConfig;
import br.com.datacross.config.RestClientConfig;
import br.com.datacross.dto.GetBrasilApiCnpj;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BrasilApiService {

    private final BrasilApiConfig brasilApi;
    private final RestClientConfig brasilApiRestClient;

    public GetBrasilApiCnpj fingCnpj(String cnpj) {

        return brasilApiRestClient.brasilApiRestClient().build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path(brasilApi.cnpjUrl())
                        .build(cnpj))
                .retrieve()
                .body(GetBrasilApiCnpj.class);

    }

}
