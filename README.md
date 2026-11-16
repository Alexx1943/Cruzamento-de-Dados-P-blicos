# 🔎 Cruzamento de Dados Públicos

> Reúna, em uma única consulta, informações que hoje estão espalhadas por vários portais do governo, sobre empresas e sobre a atuação de figuras públicas.

![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![Java](https://img.shields.io/badge/Java-Spring%20Boot-green)

---

## 📌 Sobre o projeto

Os dados públicos brasileiros são abundantes, mas **espalhados**. O cadastro das empresas fica na Receita Federal, os contratos e as sanções no Portal da Transparência, os processos nos tribunais, os gastos parlamentares na Câmara e no Senado, e as candidaturas no TSE. Para ter uma visão completa, é preciso consultar cada fonte separadamente e juntar tudo à mão.

Este projeto automatiza esse trabalho: consulta APIs públicas, **cruza as informações** e gera **relatórios consolidados**.

O projeto é organizado em **módulos**, cada um focado em um tipo de entidade:

| Módulo | Pergunta que responde |
|---|---|
| 🏢 **Empresas** | *"Esta empresa tem contratos com o governo, aparece em cadastros de sanções e responde a processos ligados a elas?"* |
| 🏛️ **Figuras públicas** | *"Como este parlamentar usa a verba pública, quem financiou sua campanha e há empresas ligadas a ele que contratam com o governo?"* |

### Casos de uso

- Verificar fornecedores antes de fechar negócio
- Apoiar análises de compliance
- Controle social e fiscalização do uso de recursos públicos
- Estudo e pesquisa sobre contratações públicas e atividade parlamentar

---

## 🏢 Módulo 1: Empresas

A partir de um **CNPJ**, o sistema:

1. **Cadastro:** busca os dados da empresa e o quadro societário na BrasilAPI.
2. **Contratos:** lista os contratos da empresa com o governo federal.
3. **Sanções:** verifica se a empresa aparece no CEIS (empresas inidôneas e suspensas) ou no CNEP (empresas punidas).
4. **Processos:** para cada sanção que informa um número de processo, consulta o andamento no DataJud.
5. **Consolidação:** junta tudo e gera alertas como *"empresa com contrato ativo e sanção vigente"*.

```mermaid
flowchart TD
    U[CNPJ] --> B[BrasilAPI<br/>dados cadastrais e sócios]
    U --> T1[Portal da Transparência<br/>contratos federais]
    U --> T2[Portal da Transparência<br/>sanções CEIS / CNEP]
    T2 -->|número do processo| D[DataJud<br/>andamento do processo]
    B & T1 & T2 & D --> C[Cruzamento e consolidação]
    C --> R[Relatório da empresa]
```

---

## 🏛️ Módulo 2: Figuras públicas

A partir do **identificador oficial** de um parlamentar ou candidato (nunca apenas pelo nome, para evitar confusão com homônimos), o sistema:

1. **Mandato:** busca dados do parlamentar, votações e proposições nas APIs da Câmara ou do Senado.
2. **Gastos:** lista as despesas da cota parlamentar (CEAP), com fornecedores, valores e datas.
3. **Campanha:** consulta no TSE os bens declarados e as doações recebidas.
4. **Cruzamento com o Módulo 1:** verifica se os **fornecedores** pagos com a cota parlamentar ou os **doadores** de campanha são empresas com contratos públicos ou sanções.
5. **Consolidação:** gera um relatório com os fatos encontrados e suas fontes.

```mermaid
flowchart TD
    P[ID do parlamentar / candidato] --> CA[Câmara / Senado<br/>mandato e cota parlamentar]
    P --> TSE[TSE<br/>bens e doações de campanha]
    CA -->|CNPJ dos fornecedores| M1[Módulo Empresas]
    TSE -->|CNPJ dos doadores| M1
    CA & TSE & M1 --> C[Cruzamento e consolidação]
    C --> R[Relatório da atuação pública]
```

> 💡 **Inspiração:** a [Operação Serenata de Amor](https://github.com/okfn-brasil/serenata-de-amor) é um projeto open source brasileiro que usou ciência de dados para analisar os gastos da cota parlamentar e apontar reembolsos suspeitos.

---

## 🌐 Fontes de dados

| API | Dados utilizados | Módulo | Oficial? | Autenticação |
|---|---|---|---|---|
| [BrasilAPI](https://brasilapi.com.br/) | Cadastro de CNPJ, CNAE, quadro societário | Empresas | Não (comunitária, espelha a Receita Federal) | Nenhuma |
| [Portal da Transparência (CGU)](https://portaldatransparencia.gov.br/api-de-dados) | Contratos, sanções (CEIS/CNEP), acordos de leniência | Empresas | Sim | Chave gratuita via conta Gov.br |
| [API Pública do DataJud (CNJ)](https://www.cnj.jus.br/sistemas/datajud/api-publica/) | Metadados e movimentações de processos | Empresas | Sim | Chave pública ([wiki do CNJ](https://datajud-wiki.cnj.jus.br/api-publica/acesso)) |
| [Dados Abertos da Câmara](https://dadosabertos.camara.leg.br/) | Deputados, cota parlamentar, votações, proposições | Figuras públicas | Sim | Nenhuma |
| [Dados Abertos do Senado](https://www12.senado.leg.br/dados-abertos) | Senadores, votações, despesas | Figuras públicas | Sim | Nenhuma |
| [Dados Abertos do TSE](https://dadosabertos.tse.jus.br/) | Candidatos, bens declarados, prestação de contas | Figuras públicas | Sim | Nenhuma (arquivos para download) |

> ⚠️ **Sobre o DataJud:** a API pública não expõe os dados das partes, então **não é possível buscar processos por CNPJ ou por nome**. O projeto consulta processos **a partir do número** informado nos registros de sanções.

---

## 🛠️ Tecnologias

- **Java 21** + **Spring Boot**
- **Spring Web / RestClient** para consumir as APIs
- **Spring Data JPA** + **PostgreSQL** para persistência e cache das consultas
- **Docker Compose** para subir o banco
- **Spring Batch** (opcional, no futuro) para importar os arquivos do TSE e fazer atualizações em lote

---

## ⚙️ Configuração

As chaves de acesso **não devem ser colocadas no código**. Configure-as como variáveis de ambiente:

```bash
export TRANSPARENCIA_API_KEY=sua-chave-do-portal-da-transparencia
export DATAJUD_API_KEY=chave-publica-vigente-do-datajud
```

- **Portal da Transparência:** solicite a chave em [portaldatransparencia.gov.br/api-de-dados](https://portaldatransparencia.gov.br/api-de-dados). É preciso ter conta Gov.br nível Prata/Ouro ou login com autenticação em dois fatores.
- **DataJud:** copie a chave vigente da [wiki do CNJ](https://datajud-wiki.cnj.jus.br/api-publica/acesso). O CNJ pode trocá-la a qualquer momento.

---

## 🚀 Como executar

> 🚧 Em construção. As instruções serão completadas conforme o projeto avança.

```bash
git clone https://github.com/<seu-usuario>/<nome-do-repositorio>.git
cd <nome-do-repositorio>
docker compose up -d      # sobe o PostgreSQL
./mvnw spring-boot:run    # inicia a aplicação
```

### Endpoints planejados

```http
GET /api/empresas/{cnpj}/relatorio
GET /api/parlamentares/{id}/relatorio
```

Exemplo de resposta do módulo de empresas:

```json
{
  "cnpj": "33000167000101",
  "razaoSocial": "PETROLEO BRASILEIRO S A PETROBRAS",
  "situacaoCadastral": "ATIVA",
  "contratosFederais": { "quantidade": 0, "valorTotal": 0.0 },
  "sancoes": [],
  "processos": [],
  "alertas": []
}
```

---

## 🗺️ Roadmap

### Módulo 1: Empresas
- [ ] Consulta de CNPJ na BrasilAPI e persistência no PostgreSQL
- [ ] Integração com o Portal da Transparência: contratos
- [ ] Integração com o Portal da Transparência: sanções (CEIS e CNEP)
- [ ] Integração com o DataJud a partir dos números de processo das sanções
- [ ] Relatório consolidado com alertas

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

---

## ⚖️ Ética e conformidade

O projeto trata apenas **dados públicos** e segue a LGPD, que exige que o uso de dados de acesso público respeite a finalidade e o interesse público que justificaram sua divulgação.

### Princípios gerais
- **Fatos, não conclusões.** Os relatórios mostram o que foi encontrado e de onde veio, por exemplo *"gasto X em tal data, fonte Y"*. Um dado atípico **não é prova de irregularidade**, e constar em um processo ou cadastro não significa culpa.
- **Termos de uso respeitados.** O projeto segue os termos de cada API, incluindo o do DataJud, que proíbe usar a API para coletar dados pessoais de terceiros sem consentimento.
- **Identificadores oficiais.** As entidades são ligadas por CNPJ ou por IDs oficiais (Câmara, Senado, TSE), nunca apenas por nome, para evitar associar pessoas inocentes por homonímia.

### Pessoas físicas
O sistema **não cria perfis de cidadãos comuns**. Pessoas físicas aparecem apenas em dois contextos:

1. **Sócios de empresas**, exibidos somente dentro do relatório da empresa consultada;
2. **Figuras públicas** (parlamentares e candidatos), analisadas **exclusivamente no exercício da função pública**.

| ✅ Escopo do projeto | ❌ Fora do escopo |
|---|---|
| Gastos com dinheiro público | Endereço, telefone e contatos pessoais |
| Votações e proposições | Família e vida pessoal |
| Bens declarados e doações de campanha | Dados de saúde, religião ou orientação |
| Empresas ligadas e seus contratos públicos | Familiares que não são figuras públicas |

### Neutralidade
As mesmas análises são aplicadas a **todas** as figuras públicas, independentemente de partido ou posição política.

---

## 🔭 Visão de futuro

Este projeto é a primeira etapa de uma ideia maior: um **motor de análise** que cruze mais fontes públicas (dados da CVM, diários oficiais, notícias) e organize tudo em um grafo de conhecimento.

---

## 👤 Autor

**Alex Tavares de Oliveira**
Estudante de Análise e Desenvolvimento de Sistemas, UniFECAF

---

## 📄 Licença

A definir.
