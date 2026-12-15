package br.com.datacross.dto.portalTrasparencia;

import java.util.List;

public record GetPortalTransparenciaApiAcordosLeniencia(
        Integer id,
        String dataInicioAcordo,
        String dataFimAcordo,
        String orgaoResponsavel,
        String situacaoAcordo,
        List<Sancoes> sancoes,
        Integer quantidade
) {


    public record Sancoes(
            String nomeInformadoOrgaoResponsavel,
            String razaoSocial,
            String nomeFantasia,
            String cnpj,
            String cnpjFormatado
    ) {
    }
}
