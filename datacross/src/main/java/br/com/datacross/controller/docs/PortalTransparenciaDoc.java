
package br.com.datacross.controller.docs;

import br.com.datacross.dto.portalTrasparencia.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(
        name = "Portal da Transparência API",
        description = "Acesso a dados públicos do Portal da Transparência"
)
public interface PortalTransparenciaDoc {

    @Operation(
            summary = "Busca por registros no CNEP",
            description = "Este endpoint consulta os registros de empresas e pessoas sancionadas no Cadastro Nacional de Empresas Punidas, utilizando o CNPJ informado.",
            responses = {
                    @ApiResponse(description = "",
                    responseCode = "200",
                    content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema =  @Schema(implementation = GetPortalTransparenciaApiCnep.class)))
                    )}
    )
    ResponseEntity<List<GetPortalTransparenciaApiCnep>> findCnep(
             String cnpj,
             Integer paginas
    );

    @Operation(
            summary = "Busca por contratos governamentais de uma empresa",
            description = "Este endpoint busca os contratos e vínculos registrados entre a empresa identificada pelo CNPJ informado e o governo federal.",
            responses = {
                    @ApiResponse(description = "",
                            responseCode = "200",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema =  @Schema(implementation = GetPortalTransparenciaApiCpf_Cnpj.class)))
                    )}
    )
    ResponseEntity<List<GetPortalTransparenciaApiCpf_Cnpj>> findCpf_Cnpj(
          String cnpj, Integer paginas
    );

    @Operation(
            summary = "Busca por licitações públicas",
            description = "Este endpoint busca as licitações realizadas pelo órgão público informado, permitindo filtrar pelo período desejado e navegar pelos resultados por meio da paginação.",
            responses = {
                    @ApiResponse(description = "",
                            responseCode = "200",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema =  @Schema(implementation = GetPortalTransparenciaApiLicitacao.class)))
                    )}

    )
    ResponseEntity<List<GetPortalTransparenciaApiLicitacao>> findLicitacoes(
             String codigoOrgao,
             Integer pagina,
             String dataInicial,
             String dataFinal
    );

    @Operation(
            summary = "Busca por contratos públicos",
            description = "Este endpoint busca os contratos firmados pelo órgão público informado com o governo federal, permitindo filtrar pelo período desejado e navegar pelos resultados por meio da paginação.",
            responses = {
                    @ApiResponse(description = "",
                            responseCode = "200",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema =  @Schema(implementation = GetPortalTransparenciaApiContrato.class)))
                    )}
    )
    ResponseEntity<List<GetPortalTransparenciaApiContrato>> findContrato(
             String dataInicial,
             String dataFinal,
             String codigoOrgao,
             Integer pagina
    );

    @Operation(
            summary = "Busca por todos os contratos públicos",
            description = "Este endpoint busca todos os contratos firmados pelo órgão público informado com o governo federal, considerando o período definido pelas datas inicial e final.",
            responses = {
                    @ApiResponse(description = "",
                            responseCode = "200",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema =  @Schema(implementation = GetPortalTransparenciaApiContrato.class)))
                    )}
    )
    ResponseEntity<List<GetPortalTransparenciaApiContrato>> findTodosContratos(
             String dataInicial,
             String dataFinal,
             String codigoOrgao
    );

    @Operation(
            summary = "Busca por registros no CEIS",
            description =
                    "Este endpoint consulta registros de empresas e pessoas sancionadas no Cadastro Nacional de Empresas Inidôneas e Suspensas (CEIS), permitindo filtrar por CNPJ, nome do sancionado, órgão sancionador e período da sanção.",
            responses = {
                    @ApiResponse(description = "",
                            responseCode = "200",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema =  @Schema(implementation = GetPortalTransparenciaApiCeis.class)))
                    )}
    )
    ResponseEntity<List<GetPortalTransparenciaApiCeis>> findCies(
            String cnpj,
            String nomeSancionado,
            String orgaoSancionador,
            String dataInicialSancao,
            String dataFinalSancao
    );

    @Operation(
            summary = "Busca por acordos de leniência",
            description = "Este endpoint busca os acordos de leniência registrados no governo federal, permitindo filtrar por CNPJ ou nome do sancionado, situação do acordo e período da sanção, além de possibilitar a paginação dos resultados.",
            responses = {
                    @ApiResponse(description = "",
                            responseCode = "200",
                            content = @Content(mediaType = MediaType.APPLICATION_JSON_VALUE, array = @ArraySchema(schema =  @Schema(implementation = GetPortalTransparenciaApiAcordosLeniencia.class)))
                    )}
    )
    ResponseEntity<List<GetPortalTransparenciaApiAcordosLeniencia>> findAcordosLeniencia(
             String cnpjSancionado,
             String nomeSancionado,
             String situacao,
             String dataInicialSancao,
             String dataFinalSancao,
             Integer pagina
    );
}
