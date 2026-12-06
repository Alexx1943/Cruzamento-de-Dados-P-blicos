package br.com.datacross.service;

import br.com.datacross.config.BrasilApiConfig;
import br.com.datacross.dto.GetBrasilApi;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
public class BrasilApiService {

    private final BrasilApiConfig brasilApi;
    private final RestClient.Builder brasilApiRestClient;

    public GetBrasilApi fingCnpj(String cnpj) {

        return brasilApiRestClient.build()
                .get()
                .uri(brasilApi.base_url() + brasilApi.cnpj(), cnpj)
                .retrieve()
                .body(GetBrasilApi.class);
    }
}
