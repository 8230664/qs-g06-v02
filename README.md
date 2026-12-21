# Feira de Vinhos — Projeto de partida

Projeto pedagógico de **Java 17**, Maven e consola. Permite registar receitas e despesas de uma feira de vinhos, consultar movimentos e obter totais e saldo financeiro. **O código foi deliberadamente preparado com vários problemas de qualidade para um trabalho prático.** Não interpretar a presença de avisos de Checkstyle/PMD como um erro de instalação.

## Requisitos

- JDK 17 (ou JDK que consiga compilar com `--release 17`).
- Maven 3.9.x compatível com Java 17 ou a janela Maven do IntelliJ IDEA.
- Acesso a Maven Central na primeira execução para descarregar dependências e plugins.

## Como abrir e usar no IntelliJ IDEA

1. Abrir a pasta do projeto ou o ficheiro `pom.xml` no IntelliJ.
2. Selecionar JDK 17 na configuração do projeto.
3. Aguardar a importação do projeto Maven e o descarregamento inicial das dependências.
4. Executar `pt.feiravinhos.AplicacaoFeiraVinhos.main()`.
5. Escolher a opção **6 — Simulacao de Utilizacao**. A aplicação regista quatro movimentos de exemplo, apresenta os movimentos e calcula as receitas, despesas e saldo.
6. Voltar ao menu principal: o **resumo financeiro é apresentado no topo e reflete sempre os movimentos existentes**.

A simulação só acrescenta movimentos na **primeira** execução; se for selecionada de novo, não duplica os exemplos. Se tiverem sido criados outros movimentos anteriormente, os resultados incluirão também esses movimentos.

Os quatro movimentos de exemplo totalizam **850,00 EUR** de receitas e **300,00 EUR** de despesas, com saldo de **550,00 EUR** (na ausência de outros movimentos).

## Maven — comandos essenciais

A janela **Maven > Lifecycle** do IntelliJ permite executar `clean`, `compile`, `test`, `package` e `verify`. É também possível escrever na consola:

```bash
mvn clean verify
```

Comandos úteis para análises individuais:

```bash
mvn test
mvn checkstyle:checkstyle
mvn pmd:pmd
mvn jacoco:report
```

**Nota:** `jacoco:report` necessita de dados de execução dos testes, que são normalmente obtidos após `mvn test` na mesma árvore de construção. A forma mais simples de gerar a cobertura e os relatórios é executar `mvn clean verify`.

Os relatórios deverão surgir, em função dos objetivos executados e da versão do plugin, em locais como:

- Testes JUnit/Surefire: `target/surefire-reports/`
- JaCoCo: `target/site/jacoco/index.html`
- Checkstyle: `target/checkstyle-result.xml` e/ou `target/site/checkstyle.html`
- PMD: `target/pmd.xml` e/ou `target/site/pmd.html`

O `pom.xml` já aponta para os ficheiros de regras:

- `config/checkstyle.xml`
- `config/pmd-ruleset.xml`

**Importante:** O projeto inicial contém problemas de qualidade introduzidos intencionalmente. O `pom.xml` está preparado para permitir a execução local dos testes unitários e a geração dos relatórios JaCoCo, Checkstyle e PMD.

O `pom.xml` inclui também um perfil Maven denominado `github`, que ativa os controlos de qualidade exigidos no TP.

Para executar os testes e gerar os relatórios localmente, sem ativar estes controlos adicionais, utilize:

`mvn clean verify`

Para executar os testes e aplicar também os controlos de qualidade, utilize:

`mvn -Pgithub clean verify`

Quando o perfil `github` está ativo, a construção deve falhar se algum teste unitário falhar, se a cobertura global de linhas do código de produção for inferior a 50% ou se forem detetadas violações das regras Checkstyle e PMD configuradas.

É normal que a versão inicial do projeto não cumpra todos estes critérios, pois contém poucos testes unitários e problemas de qualidade propositadamente introduzidos.

Durante a realização do TP, o grupo deverá criar e configurar o pipeline GitHub Actions no ficheiro `.github/workflows/ci.yml`, de modo a executar os controlos através do perfil `github`.

O pipeline deve executar o comando:

`mvn --batch-mode -Pgithub clean verify`

## Código e testes

- Código de produção: `src/main/java/pt/feiravinhos/`
- Testes de exemplo: `src/test/java/pt/feiravinhos/`
- Os alunos deverão desenvolver testes unitários para os diferentes comportamentos da aplicação, de modo a atingir a cobertura global mínima de 50% exigida no enunciado.

Este projeto é uma base pedagógica de partida; a V2 será elaborada pelos estudantes.
