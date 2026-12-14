
package br.com.datacross.dto.portalTrasparencia;

public record GetPortalTransparenciaApiLicitacao(
        Long id,
        Licitacao licitacao,
        String dataResultadoCompra,
        String dataAbertura,
        String dataReferencia,
        String dataPublicacao,
        String situacaoCompra,
        String modalidadeLicitacao,
        String instrumentoLegal,
        Double valor,
        Municipio municipio,
        UnidadeGestora unidadeGestora
) {

    public record Licitacao(
            String numero,
            String objeto,
            String numeroProcesso,
            String contatoResponsavel
    ) {
    }

    public record Municipio(
            String codigoIBGE,
            String nomeIBGE,
            String codigoRegiao,
            String nomeRegiao,
            String pais,
            Uf uf
    ) {
    }

    public record Uf(
            String sigla,
            String nome
    ) {
    }

    public record UnidadeGestora(
            String codigo,
            String nome,
            String descricaoPoder,
            OrgaoVinculado orgaoVinculado,
            OrgaoMaximo orgaoMaximo
    ) {
    }

    public record OrgaoVinculado(
            String codigoSIAFI,
            String cnpj,
            String sigla,
            String nome
    ) {
    }

    public record OrgaoMaximo(
            String codigo,
            String sigla,
            String nome
    ) {
    }
}
