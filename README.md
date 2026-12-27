# 🔎 Cruzamento de Dados Públicos

> Digite um ticker da B3 e descubra o que os dados públicos dizem sobre a empresa por trás dele, muito além da cotação.

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-brightgreen)
![MySQL](https://img.shields.io/badge/MySQL-8-blue)

## 📌 Sobre o projeto

As plataformas de mercado respondem bem a perguntas sobre o **ativo**: cotação, dividendos, indicadores, balanços. Mas elas não contam se a **empresa** por trás do ticker tem contratos com o governo, já foi sancionada, firmou acordo de leniência ou responde a processos ligados a essas sanções.

Essas informações são públicas, mas estão em portais diferentes, em formatos diferentes, e **nenhum deles aponta para o outro**. O Portal da Transparência não sabe o que é `BRKM5`, e a bolsa não publica as sanções da CGU.

Este projeto constrói essa ponte. A partir de um ticker, ele identifica a empresa, consulta várias fontes públicas, liga os registros encontrados e entrega uma pesquisa aprofundada, com a fonte de cada informação.

### Inspiração

A ideia vem de plataformas de integração de dados como as da **Palantir**, que organizam bases isoladas em uma **ontologia**: em vez de tabelas soltas, há objetos (empresa, contrato, sanção) e relações entre eles. Aqui, o mesmo conceito é aplicado em escala de estudo e somente a dados públicos brasileiros. O projeto não tem vínculo com a Palantir.

### Casos de uso

- Pesquisar uma empresa listada além dos indicadores financeiros
- Conhecer a relação de uma companhia com o setor público
- Apoiar análises de compliance e governança
- Estudar integração de dados e contratações públicas

## 🧭 Como funciona

O ticker é a porta de entrada, e o **CNPJ** é a chave que liga o mercado financeiro às bases do governo.

```mermaid
flowchart LR
    T["Ticker<br/>ex.: BRKM5"] --> B["Dados de mercado<br/>do ativo"]
    B --> C{"CNPJ<br/>da empresa"}
    C --> R["BrasilAPI<br/>cadastro e sócios"]
    C --> P["Portal da Transparência<br/>contratos, sanções, leniência"]
    C --> V["CVM<br/>documentos da companhia"]
    P --> D["DataJud<br/>processos das sanções"]
    R --> X["Cruzamento"]
    P --> X
    V --> X
    D --> X
    B --> X
    X --> F["Relatório do ticker<br/>fatos, ligações e fontes"]
```

1. **Identificar:** a partir do ticker, obtém os dados do ativo e o CNPJ da empresa.
2. **Enriquecer:** usa o CNPJ para consultar as demais fontes.
3. **Ligar:** relaciona os registros e classifica cada ligação.
4. **Apresentar:** gera um relatório com os fatos, as ligações e a origem de cada dado.

## 🔗 O cruzamento

As fontes não trazem uma correlação explícita entre si. Por isso, toda ligação criada pelo sistema informa **como** foi feita e **quão forte** ela é:

| Tipo | Como é feita | Exemplo |
|---|---|---|
| 🟢 **Direta** | Os dois registros têm o mesmo identificador oficial | O CNPJ do ticker é o mesmo que aparece na sanção |
| 🟡 **Derivada** | A ligação passa por um intermediário | O contrato é de uma filial, com a mesma raiz de CNPJ (8 primeiros dígitos) |
| ⚪ **Contextual** | Os registros só compartilham período ou setor | Uma sanção foi publicada na mesma semana de uma queda na cotação |

⚠️ Uma ligação contextual **não indica causa**. Ela aparece como ponto de partida para investigação, nunca como conclusão.

### Modelo de objetos

| Objeto | Identificador | Relações |
|---|---|---|
| Ativo | Ticker | é emitido por → Empresa |
| Empresa | CNPJ | tem → Sócios, Contratos, Sanções, Acordos, Documentos |
| Contrato | ID no Portal da Transparência | é firmado com → Órgão público |
| Sanção | ID no CEIS/CNEP | é aplicada por → Órgão público; pode citar → Processo |
| Acordo de leniência | ID no Portal da Transparência | é firmado com → Órgão público |
| Processo | Número CNJ | é citado em → Sanção |

### Perguntas que o cruzamento deve responder

- A empresa deste ticker tem contrato vigente com o governo e sanção ativa ao mesmo tempo?
- Quanto ela recebe em contratos federais, comparado à sua receita?
- Suas filiais aparecem em cadastros de sanções?
- Que fatos públicos ocorreram perto de uma variação forte na cotação?

## 🌐 Fontes de dados

| Fonte | O que acrescenta à pesquisa | Oficial? | Autenticação | Integração |
|---|---|---|---|---|
| Dados de mercado | Cotação, histórico, dividendos e indicadores do ativo | A definir | A definir | 🔜 Próxima etapa |
| BrasilAPI | Cadastro de CNPJ, CNAE, quadro societário | Não (comunitária, espelha a Receita Federal) | Nenhuma | ✅ Pronta |
| Portal da Transparência (CGU) | Contratos, sanções (CEIS/CNEP), acordos de leniência | Sim | Chave gratuita via conta Gov.br | ✅ Pronta |
| [Dados Abertos da CVM](https://dados.cvm.gov.br) | Cadastro das companhias, demonstrações financeiras, formulário de referência | Sim | Nenhuma (arquivos para download) | 🔜 Planejada |
| API Pública do DataJud (CNJ) | Metadados e movimentações de processos | Sim | Chave pública (wiki do CNJ) | 🔜 Planejada |
| Dados Abertos da Câmara e do Senado | Gastos parlamentares pagos à empresa | Sim | Nenhuma | 💡 Em estudo |

⚠️ **Sobre o DataJud:** a API pública não expõe os dados das partes, então não é possível buscar processos por CNPJ ou por nome. O projeto consultará processos a partir do número informado nos registros de sanções. Muitas sanções vêm de processos **administrativos**, que não estão no DataJud; por isso, só serão consultados os números no padrão do CNJ (20 dígitos).

## 🚦 Situação atual

As consultas por **CNPJ**, que são a base do enriquecimento, estão prontas: cadastro, contratos, sanções e acordos de leniência. A entrada por **ticker** e o cruzamento são as próximas etapas.

## 🛠️ Tecnologias

- **Java 21** + **Spring Boot 4**
- **Spring Web MVC** / **RestClient** para expor a API e consumir as APIs públicas
- **Spring Data JPA** + **MySQL** para persistência e cache das consultas (em preparação)
- **Spring Batch** para importar os arquivos CSV da CVM (planejado)
- **springdoc-openapi** (Swagger UI) para documentar e testar os endpoints
- **Lombok** para reduzir código repetitivo
- **Maven multi-módulo** para organizar o projeto em módulos

## 📁 Estrutura do projeto

```
Cruzamento-de-Dados-P-blicos/
├── pom.xml              # agregador: lista os módulos
├── parent-project/
│   └── pom.xml          # pai: versão do Java, dependências e plugins comuns
├── datacross/           # consultas por CNPJ (aplicação Spring Boot)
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

## 📡 Endpoints

### Disponíveis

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

### Planejado: relatório do ticker

```
GET /api/ativos/{ticker}/relatorio
```

Formato previsto, resumido e com valores ilustrativos:

```json
{
  "ticker": "BRKM5",
  "ativo": { "preco": 0.0, "moeda": "BRL", "fonte": "Dados de mercado" },
  "empresa": {
    "cnpj": "42150391000170",
    "razaoSocial": "BRASKEM S.A",
    "fonte": "BrasilAPI"
  },
  "contratosFederais": { "quantidade": 0, "valorTotal": 0.0, "fonte": "Portal da Transparência" },
  "sancoes": [],
  "acordosLeniencia": [
    { "id": 900001, "situacao": "Em Execução", "fonte": "Portal da Transparência" }
  ],
  "processos": [],
  "ligacoes": [
    {
      "de": "Empresa 42150391000170",
      "para": "Acordo de leniência 900001",
      "tipo": "DIRETA",
      "criterio": "mesmo CNPJ"
    }
  ],
  "alertas": []
}
```

## 🗺️ Roadmap

### Etapa 1: Consultas por CNPJ

- [x] Cadastro e quadro societário na BrasilAPI
- [x] Contratos no Portal da Transparência
- [x] Sanções (CEIS e CNEP) e acordos de leniência

### Etapa 2: Entrada por ticker

- [ ] Integração com uma fonte de dados de mercado
- [ ] Identificação do CNPJ a partir do ticker
- [ ] Relatório do ticker reunindo as fontes já integradas
- [ ] Tratamento global de erros

### Etapa 3: Cruzamento

- [ ] Modelo de objetos e ligações no MySQL
- [ ] Classificação das ligações (direta, derivada, contextual)
- [ ] Busca por filiais pela raiz do CNPJ
- [ ] Alertas, como "contrato vigente e sanção ativa"

### Etapa 4: Mais fontes

- [ ] Importação dos arquivos da CVM com Spring Batch
- [ ] DataJud, a partir dos números de processo das sanções
- [ ] Gastos parlamentares pagos à empresa (Câmara e Senado)
- [ ] Suporte a FIIs e outros fundos

### Geral

- [ ] Cache das consultas e controle de limite de requisições (HTTP 429)
- [ ] Testes automatizados das integrações
- [ ] Interface web com visualização das ligações em grafo

## ⚖️ Ética e conformidade

O projeto trata apenas dados públicos e segue a LGPD, que exige que o uso de dados de acesso público respeite a finalidade e o interesse público que justificaram sua divulgação.

- **Fatos, não conclusões.** O relatório mostra o que foi encontrado e de onde veio. Um dado atípico não é prova de irregularidade, e constar em um processo ou cadastro não significa culpa.
- **Identificadores oficiais.** As entidades são ligadas por CNPJ, ticker ou número de processo, nunca apenas por nome, para evitar homônimos.
- **O foco é a empresa.** O sistema não cria perfis de pessoas. Sócios aparecem somente dentro do relatório da empresa consultada, e parlamentares, apenas pelos gastos públicos que envolvam essa empresa.
- **Neutralidade.** As mesmas análises se aplicam a todas as empresas e a todos os partidos.
- **Termos de uso respeitados.** O projeto segue os termos de cada API, incluindo o do DataJud, que proíbe usar a API para coletar dados pessoais de terceiros sem consentimento.

📉 **Este projeto não é recomendação de investimento.** As informações têm fim educacional e informativo.

## 👤 Autor

**Alex Tavares de Oliveira**
Estudante de Análise e Desenvolvimento de Sistemas, UniFECAF
GitHub: [@Alexx1943](https://github.com/Alexx1943)

## 📄 Licença

A definir.
