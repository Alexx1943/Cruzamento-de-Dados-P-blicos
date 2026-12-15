package br.com.datacross.dto.portalTrasparencia;

import java.util.List;

public record GetPortalTransparenciaApiCeis(
        Long id,
        String dataReferencia,
        String dataInicioSancao,
        String dataFimSancao,
        String dataPublicacaoSancao,
        String dataTransitadoJulgado,
        String dataOrigemInformacao,
        TipoSancao tipoSancao,
        FonteSancao fonteSancao,
        List<Fundamentacao> fundamentacao,
        OrgaoSancionador orgaoSancionador,
        Sancionado sancionado,
        Pessoa pessoa,
        String textoPublicacao,
        String linkPublicacao,
        String detalhamentoPublicacao,
        String numeroProcesso,
        String abrangenciaDefinidaDecisaoJudicial,
        String informacoesAdicionaisDoOrgaoSancionador
) {

    public record TipoSancao(
            String descricaoResumida,
            String descricaoPortal
    ) {
    }

    public record FonteSancao(
            String nomeExibicao,
            String telefoneContato,
            String enderecoContato
    ) {
    }

    public record Fundamentacao(
            String codigo,
            String descricao
    ) {
    }

    public record OrgaoSancionador(
            String nome,
            String siglaUf,
            String poder,
            String esfera
    ) {
    }

    public record Sancionado(
            String nome,
            String codigoFormatado
    ) {
    }

    public record Pessoa(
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