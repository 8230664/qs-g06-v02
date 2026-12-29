# Evidências de CI/CD

## 1. Repositório GitHub

Repositório da versão V02 do projeto Feira de Vinhos — Grupo 06:

https://github.com/8230664/qs-g06-v02

## 2. Controlos de qualidade

O pipeline de integração contínua foi configurado através do GitHub Actions, no ficheiro `.github/workflows/ci.yml`, utilizando o perfil `github` do Maven.

O comando executado é:

`mvn --batch-mode -Pgithub clean verify`

O pipeline aplica os seguintes controlos de qualidade:

| Ferramenta | Controlo de qualidade |
|---|---|
| JUnit | Execução dos testes unitários. |
| JaCoCo | Verificação da cobertura global mínima de 50% das linhas do código de produção. |
| Checkstyle | Verificação do cumprimento das cinco regras de estilo de código configuradas em `config/checkstyle.xml`. |
| PMD | Deteção de violações das duas regras de análise estática configuradas em `config/pmd-ruleset.xml`. |

O pipeline termina com falha caso algum dos critérios de qualidade não seja cumprido.

## 3. Resultados da V02

| Indicador | Resultado |
|---|---|
| Testes unitários executados | 31 |
| Testes falhados | 0 |
| Cobertura global de linhas | 59,07% |
| Violações Checkstyle | 0 |
| Violações PMD | 0 |
| Resultado do pipeline | Sucesso |

## 4. Evidência de execução

A imagem seguinte apresenta a execução n.º 14 do pipeline no GitHub Actions, realizada em 29/12/2026, após a ampliação das regras de análise estática.

- Pipeline: Qualidade de Software - CI.
- Commit: `478306a`.
- Branch: `main`.
- Resultado: Success.
- Duração total: 30 segundos.
![Execução bem-sucedida do pipeline GitHub Actions da V02](ci-cd-pipeline-sucesso.png)