# 🔎 Cruzamento de Dados Públicos

> Reúna, em uma única consulta, informações que hoje estão espalhadas por vários portais do governo, sobre empresas e sobre a atuação de figuras públicas.

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)

## 📌 Sobre o projeto

Os dados públicos brasileiros são abundantes, mas espalhados. O cadastro das empresas fica na Receita Federal, os contratos e as sanções no Portal da Transparência, os processos nos tribunais, os gastos parlamentares na Câmara e no Senado, e as candidaturas no TSE. Para ter uma visão completa, é preciso consultar cada fonte separadamente e juntar tudo à mão.

Este projeto automatiza esse trabalho: consulta APIs públicas, cruza as informações e gera relatórios consolidados.

O projeto é organizado em módulos, cada um focado em um tipo de entidade:

| Módulo | Pergunta que responde | Situação |
|---|---|---|
| 🏢 **Empresas** | "Esta empresa tem contratos com o governo, aparece em cadastros de sanções e responde a processos ligados a elas?" | Em desenvolvimento |
| 🏛️ **Figuras públicas** | "Como este parlamentar usa a verba pública, quem financiou sua campanha e há empresas ligadas a ele que contratam com o governo?" | Planejado |

### Casos de uso

- Verificar fornecedores antes de fechar negócio
- Apoiar análises de compliance
- Controle social e fiscalização do uso de recursos públicos
- Estudo e pesquisa sobre contratações públicas e atividade parlamentar

## 🏢 Módulo 1: Empresas

Todas as consultas partem do **CNPJ** da empresa.

**Já implementado**

1. **Cadastro:** busca os dados da empresa e o quadro societário na BrasilAPI.
2. **Contratos:** lista os contratos da empresa com o governo federal.
3. **Sanções:** verifica se a empresa aparece no CEIS (empresas inidôneas e suspensas) ou no CNEP (empresas punidas pela Lei Anticorrupção).
4. **Acordos de leniência:** verifica se a empresa participa de algum acordo.

**Próximas etapas**

5. **Consolidação:** junta tudo em um relatório e gera alertas como "empresa com contrato ativo e sanção vigente".
6. **Processos:** para cada sanção que informa um número de processo judicial, consulta o andamento no DataJud.

## 🏛️ Módulo 2: Figuras públicas

> Módulo planejado, ainda não implementado.

A partir do **identificador oficial** de um parlamentar ou candidato (nunca apenas pelo nome, para evitar confusão com homônimos), o sistema:

1. **Mandato:** busca dados do parlamentar, votações e proposições nas APIs da Câmara ou do Senado.
2. **Gastos:** lista as despesas da cota parlamentar (CEAP), com fornecedores, valores e datas.
3. **Campanha:** consulta no TSE os bens declarados e as doações recebidas.
4. **Cruzamento com o Módulo 1:** verifica se os fornecedores pagos com a cota parlamentar ou os doadores de campanha são empresas com contratos públicos ou sanções.
5. **Consolidação:** gera um relatório com os fatos encontrados e suas fontes.

💡 **Inspiração:** a [Operação Serenata de Amor](https://github.com/okfn-brasil/serenata-de-amor) é um projeto open source brasileiro que usou ciência de dados para analisar os gastos da cota parlamentar e apontar reembolsos suspeitos.

## 🌐 Fontes de dados

| API | Dados utilizados | Módulo | Oficial? | Autenticação | Integração |
|---|---|---|---|---|---|
| BrasilAPI | Cadastro de CNPJ, CNAE, quadro societário | Empresas | Não (comunitária, espelha a Receita Federal) | Nenhuma | ✅ Pronta |
| Portal da Transparência (CGU) | Contratos, sanções (CEIS/CNEP), acordos de leniência | Empresas | Sim | Chave gratuita via conta Gov.br | ✅ Pronta |
| API Pública do DataJud (CNJ) | Metadados e movimentações de processos | Empresas | Sim | Chave pública (wiki do CNJ) | 🔜 Planejada |
| Dados Abertos da Câmara | Deputados, cota parlamentar, votações, proposições | Figuras públicas | Sim | Nenhuma | 🔜 Planejada |
| Dados Abertos do Senado | Senadores, votações, despesas | Figuras públicas | Sim | Nenhuma | 🔜 Planejada |
| Dados Abertos do TSE | Candidatos, bens declarados, prestação de contas | Figuras públicas | Sim | Nenhuma (arquivos para download) | 🔜 Planejada |

⚠️ **Sobre o DataJud:** a API pública não expõe os dados das partes, então não é possível buscar processos por CNPJ ou por nome. O projeto consultará processos a partir do número informado nos registros de sanções. Muitas sanções vêm de processos **administrativos**, que não estão no DataJud; por isso, só serão consultados os números no padrão do CNJ (20 dígitos).

## 🛠️ Tecnologias

- **Java 21** + **Spring Boot 4**
- **Spring Web MVC** / **RestClient** para expor a API e consumir as APIs públicas
- **Spring Data JPA** + **MySQL** para persistência e cache das consultas (em preparação)
- **springdoc-openapi** (Swagger UI) para documentar e testar os endpoints
- **Lombok** para reduzir código repetitivo
- **Maven multi-módulo** para organizar o projeto em módulos
- **Spring Batch** (opcional, no futuro) para importar os arquivos do TSE e fazer atualizações em lote

## 📁 Estrutura do projeto

```
Cruzamento-de-Dados-P-blicos/
├── pom.xml              # agregador: lista os módulos
├── parent-project/
│   └── pom.xml          # pai: versão do Java, dependências e plugins comuns
├── datacross/           # módulo Empresas (aplicação Spring Boot)
│   └── src/main/java/br/com/datacross/
│       ├── config/      # RestClient e propriedades das APIs
│       ├── controller/  # endpoints REST e documentação do Swagger
│       ├── dto/         # records que representam as respostas das APIs
│       └── service/     # chamadas às APIs públicas
├── .env.example         # modelo das variáveis de ambiente
└── README.md
```

## ⚙️ Configuração

As chaves de acesso e as credenciais do banco **não ficam no código**. Elas são lidas de um arquivo `.env` na raiz do projeto, que está no `.gitignore` e nunca vai para o repositório.

Copie o modelo e preencha os valores:

```bash
cp .env.example .env
```

```properties
PORTAL_TRANSPARENCIA_TOKEN=sua-chave-do-portal-da-transparencia
DATABASE_USERNAME=seu-usuario-do-mysql
DATABASE_PASSWORD=sua-senha-do-mysql
```

A aplicação carrega esse arquivo automaticamente pelo `spring.config.import` do `application.yaml`, tanto rodando da raiz quanto de dentro do módulo.

- **Portal da Transparência:** solicite a chave em [portaldatransparencia.gov.br/api-de-dados](https://portaldatransparencia.gov.br/api-de-dados). É preciso ter conta Gov.br nível Prata/Ouro ou login com autenticação em dois fatores.
- **DataJud (integração planejada):** a chave pública vigente fica na wiki do CNJ. O CNJ pode trocá-la a qualquer momento.

## 🚀 Como executar

### Pré-requisitos

- Java 21
- Maven 3.9+ (ou o Maven Wrapper incluído no módulo `datacross`)
- MySQL rodando em `localhost:3306` (o banco `datacross` é criado automaticamente na primeira execução)

### Passos

```bash
git clone https://github.com/Alexx1943/Cruzamento-de-Dados-P-blicos.git
cd Cruzamento-de-Dados-P-blicos
cp .env.example .env          # depois preencha os valores
mvn clean install -DskipTests # compila todos os módulos
cd datacross
./mvnw spring-boot:run        # inicia a aplicação na porta 8080
```

Com a aplicação no ar, a documentação interativa fica em `http://localhost:8080/swagger-ui.html`.

## 🔗 Endpoints disponíveis

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/brasilApis/{cnpj}` | Dados cadastrais e quadro societário da empresa (BrasilAPI) |
| GET | `/transparencias/findCpf_Cnpj` | Contratos da empresa com o governo federal |
| GET | `/transparencias/cies` | Sanções da empresa no CEIS |
| GET | `/transparencias/findCnep` | Sanções da empresa no CNEP |
| GET | `/transparencias/findAcordosLeniencia` | Acordos de leniência da empresa |

### Parâmetros

Informe o CNPJ apenas com números, sem pontos, barra ou traço.

| Endpoint | Obrigatórios | Opcionais |
|---|---|---|
| `/transparencias/findCpf_Cnpj` | `cnpj`, `paginas` | - |
| `/transparencias/cies` | `cnpj`, `pagina` | `nomeSancionado`, `orgaoSancionador`, `dataInicialSancao`, `dataFinalSancao` |
| `/transparencias/findCnep` | `cnpj`, `paginas` | - |
| `/transparencias/findAcordosLeniencia` | `cnpjSancionado`, `pagina` | `nomeSancionado`, `situacao`, `dataInicialSancao`, `dataFinalSancao` |

- `pagina` e `paginas` indicam **quantas páginas buscar**, a partir da primeira. Por exemplo, `3` reúne as páginas 1, 2 e 3.
- As datas usam o formato `DD/MM/AAAA`.
- Uma lista vazia (`[]`) significa que nenhum registro foi encontrado para a consulta.

### Exemplo

```
GET http://localhost:8080/transparencias/findAcordosLeniencia?cnpjSancionado=42150391000170&pagina=1
```

```json
[
  {
    "id": 900001,
    "dataInicioAcordo": "31/05/2019",
    "dataFimAcordo": "30/01/2025",
    "orgaoResponsavel": "Controladoria-Geral da União",
    "situacaoAcordo": "Em Execução",
    "sancoes": [
      {
        "nomeInformadoOrgaoResponsavel": "BRASKEM S.A",
        "razaoSocial": "BRASKEM S.A",
        "nomeFantasia": "BRASKEM",
        "cnpj": "42150391000170",
        "cnpjFormatado": "42.150.391/0001-70"
      }
    ],
    "quantidade": 1
  }
]
```

### Endpoints planejados

- `GET /api/empresas/{cnpj}/relatorio`
- `GET /api/parlamentares/{id}/relatorio`

Formato previsto para o relatório de empresas (valores ilustrativos):

```json
{
  "cnpj": "33000167000101",
  "razaoSocial": "PETROLEO BRASILEIRO S A PETROBRAS",
  "situacaoCadastral": "ATIVA",
  "contratosFederais": { "quantidade": 0, "valorTotal": 0.0 },
  "sancoes": [],
  "acordosLeniencia": [],
  "processos": [],
  "alertas": []
}
```

## 🗺️ Roadmap

### Módulo 1: Empresas

- [x] Consulta de CNPJ na BrasilAPI
- [x] Integração com o Portal da Transparência: contratos por CNPJ
- [x] Integração com o Portal da Transparência: sanções (CEIS e CNEP) e acordos de leniência
- [ ] Relatório consolidado com alertas
- [ ] Tratamento global de erros
- [ ] Persistência das consultas no MySQL
- [ ] Integração com o DataJud a partir dos números de processo das sanções

### Módulo 2: Figuras públicas

- [ ] Integração com a API da Câmara: deputados e cota parlamentar
- [ ] Integração com a API do Senado: senadores e despesas
- [ ] Importação dos dados abertos do TSE: bens e doações de campanha
- [ ] Cruzamento de fornecedores e doadores com o Módulo 1
- [ ] Relatório consolidado da atuação pública

### Geral

- [ ] Cache das consultas e controle de limite de requisições (HTTP 429)
- [ ] Testes automatizados das integrações
- [ ] Interface web simples para consulta

## ⚖️ Ética e conformidade

O projeto trata apenas dados públicos e segue a LGPD, que exige que o uso de dados de acesso público respeite a finalidade e o interesse público que justificaram sua divulgação.

### Princípios gerais

- **Fatos, não conclusões.** Os relatórios mostram o que foi encontrado e de onde veio, por exemplo "gasto X em tal data, fonte Y". Um dado atípico não é prova de irregularidade, e constar em um processo ou cadastro não significa culpa.
- **Termos de uso respeitados.** O projeto segue os termos de cada API, incluindo o do DataJud, que proíbe usar a API para coletar dados pessoais de terceiros sem consentimento.
- **Identificadores oficiais.** As entidades são ligadas por CNPJ ou por IDs oficiais (Câmara, Senado, TSE), nunca apenas por nome, para evitar associar pessoas inocentes por homonímia.

### Pessoas físicas

O sistema **não cria perfis de cidadãos comuns**. Pessoas físicas aparecem apenas em dois contextos:

- **Sócios de empresas**, exibidos somente dentro do relatório da empresa consultada;
- **Figuras públicas** (parlamentares e candidatos), analisadas exclusivamente no exercício da função pública.

| ✅ Escopo do projeto | ❌ Fora do escopo |
|---|---|
| Gastos com dinheiro público | Endereço, telefone e contatos pessoais |
| Votações e proposições | Família e vida pessoal |
| Bens declarados e doações de campanha | Dados de saúde, religião ou orientação |
| Empresas ligadas e seus contratos públicos | Familiares que não são figuras públicas |

### Neutralidade

As mesmas análises são aplicadas a todas as figuras públicas, independentemente de partido ou posição política.

## 🔭 Visão de futuro

Este projeto é a primeira etapa de uma ideia maior: um motor de análise que cruze mais fontes públicas (dados da CVM, diários oficiais, notícias) e organize tudo em um grafo de conhecimento.

## 👤 Autor

**Alex Tavares de Oliveira**
Estudante de Análise e Desenvolvimento de Sistemas, UniFECAF
GitHub: [@Alexx1943](https://github.com/Alexx1943)

## 📄 Licença

A definir.
