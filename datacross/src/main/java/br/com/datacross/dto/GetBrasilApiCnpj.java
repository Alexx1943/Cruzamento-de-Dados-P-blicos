
package br.com.datacross.dto;

import java.util.List;

public record GetBrasilApiCnpj(
        String uf,
        String cep,
        List<Qsa> qsa,
        String cnpj,
        String pais,
        String email,
        String porte,
        String bairro,
        String numero,
        String ddd_fax,
        String municipio,
        String logradouro,
        Integer cnae_fiscal,
        Integer codigo_pais,
        String complemento,
        Integer codigo_porte,
        String razao_social,
        String nome_fantasia,
        Double capital_social,
        String ddd_telefone_1,
        String ddd_telefone_2,
        Boolean opcao_pelo_mei,
        String descricao_porte,
        Integer codigo_municipio,
        List<CnaeSecundario> cnaes_secundarios,
        String natureza_juridica,
        List<RegimeTributario> regime_tributario,
        String situacao_especial,
        Boolean opcao_pelo_simples,
        Integer situacao_cadastral,
        String data_opcao_pelo_mei,
        String data_exclusao_do_mei,
        String cnae_fiscal_descricao,
        Integer codigo_municipio_ibge,
        String data_inicio_atividade,
        String data_situacao_especial,
        String data_opcao_pelo_simples,
        String nome_cidade_no_exterior,
        Integer codigo_natureza_juridica,
        String data_exclusao_do_simples,
        Integer motivo_situacao_cadastral,
        String ente_federativo_responsavel,
        Integer identificador_matriz_filial,
        Integer qualificacao_do_responsavel,
        String descricao_situacao_cadastral,
        String descricao_tipo_de_logradouro,
        String descricao_motivo_situacao_cadastral,
        String descricao_identificador_matriz_filial
) {

    public record Qsa(
            String nome_socio,
            String qualificacao_socio,
            String faixa_etaria,
            String pais,
            String nome_representante_legal,
            String qualificacao_representante_legal,
            String cpf_cnpj_socio
    ) {
    }

    public record CnaeSecundario(
            Integer codigo,
            String descricao
    ) {
    }

    public record RegimeTributario(
            Integer ano,
            String cnpj_da_scp,
            String forma_de_tributacao,
            Integer quantidade_de_escrituracoes
    ) {
    }
}
