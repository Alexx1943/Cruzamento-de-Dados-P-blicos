
package br.com.datacross.dto.portalTrasparencia;

public record GetPortalTransparenciaApiContrato(
        Long id,
        String numero,
        String objeto,
        String numeroProcesso,
        String fundamentoLegal,
        Compra compra,
        String situacaoContrato,
        String modalidadeCompra,
        UnidadeGestora unidadeGestora,
        UnidadeGestoraCompras unidadeGestoraCompras,
        String dataAssinatura,
        String dataPublicacaoDOU,
        String dataInicioVigencia,
        String dataFimVigencia,
        Fornecedor fornecedor,
        Double valorInicialCompra,
        Double valorFinalCompra
) {

    public record Compra(
            String numero,
            String objeto,
            String numeroProcesso,
            String contatoResponsavel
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

    public record UnidadeGestoraCompras(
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

    public record Fornecedor(
            Long id,
            String cpfFormatado,
            String cnpjFormatado,
            String numeroInscricaoSocial,
            String nome,
            String razaoSocialReceita,
            String nomeFantasiaReceita,
            String tipo
    ) {
    }
}
