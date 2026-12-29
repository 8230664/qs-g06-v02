# Feira de Vinhos — V02 — Grupo 06

Projeto desenvolvido no âmbito da unidade curricular de Qualidade de Software, utilizando Java 17, Maven e uma interface de consola.

A aplicação permite registar receitas e despesas de uma feira de vinhos, consultar movimentos e obter resultados financeiros.

## Requisitos

- JDK 17.
- Maven 3.9.x ou IntelliJ IDEA com suporte Maven.
- Acesso ao Maven Central para descarregar as dependências na primeira execução.

## Execução da aplicação

1. Abrir o projeto no IntelliJ IDEA.
2. Selecionar o JDK 17.
3. Importar o projeto Maven.
4. Executar `pt.feiravinhos.AplicacaoFeiraVinhos.main()`.
5. Selecionar a opção 6 — Simulação de Utilização, para executar o cenário de exemplo.

Na ausência de outros movimentos, a simulação apresenta receitas de 850,00 EUR, despesas de 300,00 EUR e um saldo de 550,00 EUR.

A repetição da simulação não duplica os movimentos de exemplo.

## Comandos Maven

| Comando | Finalidade |
|---|---|
| `mvn test` | Executar os testes unitários. |
| `mvn clean verify` | Executar os testes e gerar os relatórios de qualidade. |
| `mvn checkstyle:checkstyle` | Gerar o relatório Checkstyle. |
| `mvn pmd:pmd` | Gerar o relatório PMD. |
| `mvn -Pgithub clean verify` | Executar os testes e aplicar os controlos de qualidade. |

## Relatórios

- JUnit/Surefire: `target/surefire-reports/`
- JaCoCo: `target/site/jacoco/index.html`
- Checkstyle: `target/reports/checkstyle.html`
- PMD: `target/reports/pmd.html`

## Resultados de qualidade da V02

| Indicador | Resultado |
|---|---:|
| Problemas identificados na V01 e corrigidos | 14 |
| Testes unitários executados com sucesso | 31 |
| Cobertura global de linhas | 59,07% |
| Regras Checkstyle configuradas | 5 |
| Violações Checkstyle | 0 |
| Regras PMD configuradas | 2 |
| Violações PMD | 0 |
| Pipeline GitHub Actions | Sucesso |

## Integração contínua

O pipeline GitHub Actions encontra-se configurado no ficheiro `.github/workflows/ci.yml` e executa o comando:

`mvn --batch-mode -Pgithub clean verify`

O pipeline termina com falha caso existam testes falhados, cobertura global de linhas inferior a 50% ou violações das regras Checkstyle e PMD configuradas.

## Organização do projeto

- `src/main/java/` — Código de produção.
- `src/test/java/` — Testes unitários.
- `config/` — Configurações de análise estática.
- `docs/` — Artefactos de qualidade de software e evidências.
- `.github/workflows/` — Configuração da integração contínua.

## Repositórios

- V01: https://github.com/8230664/qs-g06-v01
- V02: https://github.com/8230664/qs-g06-v02