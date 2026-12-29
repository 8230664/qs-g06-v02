# Matriz de Rastreabilidade

## 1. Introdução

A matriz de rastreabilidade estabelece a ligação entre os requisitos funcionais e não funcionais da aplicação Feira de Vinhos, os Use Cases, as componentes implementadas, os testes realizados e os artefactos desenvolvidos.

O objetivo é identificar a correspondência entre os requisitos definidos e os mecanismos utilizados para verificar o seu cumprimento na versão V02.

## 2. Matriz de rastreabilidade dos requisitos funcionais

| Requisito | Use Case | Componente de implementação | Teste ou método de validação |
|---|---|---|---|
| RF01 – Registar receitas | UC01 | AplicacaoFeiraVinhos, GestorFinanceiro e MovimentoFinanceiro | GestorFinanceiroTest: registarMovimentoValido; validação manual do registo de uma receita. |
| RF02 – Registar despesas | UC02 | AplicacaoFeiraVinhos, GestorFinanceiro e MovimentoFinanceiro | Validação manual do registo de uma despesa; testes unitários de registo e cálculo de despesas. |
| RF03 – Listar movimentos | UC03 | GestorFinanceiro e RelatorioFinanceiro | RelatorioFinanceiroTest: gerarListaApresentaMovimentosRegistados e gerarListaSemMovimentosApresentaMensagem; validação manual da listagem. |
| RF04 – Filtrar movimentos por tipo | UC04 | AplicacaoFeiraVinhos e GestorFinanceiro | GestorFinanceiroTest: filtrarPorTipoDevolveApenasReceitas; validação manual da filtragem por receita. |
| RF05 – Consultar resumo financeiro | UC05 | AplicacaoFeiraVinhos, CalculadoraResultados e RelatorioFinanceiro | RelatorioFinanceiroTest: gerarResumoApresentaValoresCorretos e gerarResumoSemMovimentosApresentaZeros; validação manual do resumo. |
| RF06 – Consultar indicadores financeiros | UC06 | AplicacaoFeiraVinhos e CalculadoraResultados | CalculadoraResultadosTest: percentagemDespesasCalculaValorArredondado, percentagemDespesasDevolveZeroSemMovimentos e percentagemDespesasLancaExcecaoSemReceitas; validação manual dos indicadores. |
| RF07 – Executar simulação de utilização | UC07 | AplicacaoFeiraVinhos | Validação manual da simulação, dos resultados financeiros e da prevenção da duplicação dos movimentos de exemplo. |
| RF08 – Sair da aplicação | UC08 | AplicacaoFeiraVinhos | Inspeção da implementação da opção 0 do menu; sem teste unitário específico. |
| RF09 – Validar movimentos financeiros | UC01 e UC02 | MovimentoFinanceiro, GestorFinanceiro e CategoriaMovimento | GestorFinanceiroTest: registarMovimentoRejeitaValorNegativo e registarMovimentoRejeitaTipoNulo; inspeção das restantes validações implementadas. |
| RF10 – Filtrar movimentos por tipo e categoria | Não aplicável | GestorFinanceiro | GestorFinanceiroTest: filtrarPorTipoECategoriaDevolveMovimentosCorretos. |
| RF11 – Pesquisar movimentos por descrição | Não aplicável | GestorFinanceiro | GestorFinanceiroTest: pesquisarDescricaoIgnoraMaiusculasEEspacos, pesquisarDescricaoSemResultados e pesquisarDescricaoRejeitaTermoNulo. |
| RF12 – Interpretar o saldo financeiro | Não aplicável | RelatorioFinanceiro | RelatorioFinanceiroTest: testes do método interpretarSaldo, abrangendo diferentes situações financeiras e contagens inválidas. |

Os requisitos RF10, RF11 e RF12 correspondem a funcionalidades internas da aplicação, não estando diretamente disponíveis através do menu da consola.

## 3. Matriz de rastreabilidade dos requisitos não funcionais

| Requisito | Componente ou mecanismo | Teste ou método de validação | Artefacto associado |
|---|---|---|---|
| RNF01 – Usabilidade | AplicacaoFeiraVinhos | Validação manual do menu e das mensagens apresentadas. | Evidência E01 |
| RNF02 – Robustez | AplicacaoFeiraVinhos, GestorFinanceiro e MovimentoFinanceiro | Testes unitários de entradas inválidas, validação manual de uma opção de menu inválida e inspeção do tratamento de exceções. | Testes unitários e evidências E01 e E02 |
| RNF03 – Precisão dos cálculos | CalculadoraResultados e RelatorioFinanceiro | Testes unitários de cálculos financeiros, arredondamento da percentagem e apresentação do resumo. | Testes unitários e evidência E02 |
| RNF04 – Encapsulamento | MovimentoFinanceiro, FeiraVinhos e GestorFinanceiro | Inspeção dos atributos privados e da proteção das coleções; teste listarTodosProtegeListaOriginal. | Inventário de problemas e testes unitários |
| RNF05 – Manutenibilidade | Classes de produção da V02 | Inspeção das refatorações e execução da análise estática. | Inventário de problemas, diagrama de classes e evidências E03 e E04 |
| RNF06 – Qualidade do código | Checkstyle e PMD | Execução das ferramentas de análise estática, sem violações das regras configuradas. | Evidências E03 e E04 |
| RNF07 – Testabilidade | JUnit e Maven | Execução de 31 testes unitários, sem falhas nem erros. | Testes unitários e evidência E02 |
| RNF08 – Cobertura de testes | JaCoCo | Verificação da cobertura global de linhas de 59,07%, superior ao mínimo de 50%. | Evidências E05 e E06 |
| RNF09 – Portabilidade | Java 17, Maven e pom.xml | Inspeção da configuração e execução bem-sucedida do projeto em ambiente local e no GitHub Actions. | pom.xml e evidências E07 e E08 |
| RNF10 – Controlo de versões | Git e GitHub | Verificação do histórico de commits e da publicação das alterações. | Repositórios GitHub da V01 e da V02 |
| RNF11 – Integração contínua | GitHub Actions e perfil Maven github | Execução bem-sucedida da pipeline de integração contínua. | .github/workflows/ci.yml e evidências E08 e E09 |
| RNF12 – Quality Gate | Maven, JUnit, JaCoCo, Checkstyle e PMD | Inspeção da configuração dos controlos de qualidade, verificação da falha da pipeline por cobertura insuficiente e posterior execução bem-sucedida. | pom.xml, .github/workflows/ci.yml e evidências E07, E08, E09 e E10 |

## 4. Artefactos de documentação e implementação

| Artefacto | Localização |
|---|---|
| Requisitos funcionais e não funcionais | [Requisitos.md](Requisitos.md) |
| Atores e Use Cases | [Atores Use Cases.md](Atores%20Use%20Cases.md) |
| Diagrama de Use Cases | [Diagrama Use Cases.md](Diagramas/Diagrama%20Use%20Cases.md) |
| Diagrama de classes | [Diagrama Classes.md](Diagramas/Diagrama%20Classes.md) |
| Avaliação da necessidade de outros diagramas | [Avaliacao Diagramas.md](Avaliacao%20Diagramas.md) |
| Inventário de problemas | [analise-estatica-inventario-problemas.md](analise-estatica-inventario-problemas.md) |
| Código de produção | [src/main/java/pt/feiravinhos](../src/main/java/pt/feiravinhos) |
| Testes unitários | [src/test/java/pt/feiravinhos](../src/test/java/pt/feiravinhos) |
| Configuração Maven | [pom.xml](../pom.xml) |
| Configuração da pipeline | [.github/workflows/ci.yml](../.github/workflows/ci.yml) |

## 5. Evidências de validação

| ID | Evidência | Ficheiro |
|---|---|---|
| E01 | Execução da aplicação V02 | [07-execucao-v02.png](Evidências/07-execucao-v02.png) |
| E02 | Resultados dos testes unitários | [13b-quality-gate-local-v02-testes.png](Evidências/13b-quality-gate-local-v02-testes.png) |
| E03 | Análise Checkstyle | [08-checkstyle-v02.png](Evidências/08-checkstyle-v02.png) |
| E04 | Análise PMD | [09-pmd-v02.png](Evidências/09-pmd-v02.png) |
| E05 | Cobertura global de código | [12-jacoco-v02-final.png](Evidências/12-jacoco-v02-final.png) |
| E06 | Cobertura de código por classe | [12b-jacoco-v02-por-classe.png](Evidências/12b-jacoco-v02-por-classe.png) |
| E07 | Quality Gate em ambiente local | [13b-quality-gate-local-v02.png](Evidências/13b-quality-gate-local-v02.png) |
| E08 | Pipeline GitHub Actions bem-sucedida | [14-pipeline-github-v02.png](Evidências/14-pipeline-github-v02.png) |
| E09 | Testes, cobertura e análise estática na pipeline | [14c-pipeline-github-v02-testes-cobertura.png](Evidências/14c-pipeline-github-v02-testes-cobertura.png) e [14d-pipeline-github-v02-analise-estatica.png](Evidências/14d-pipeline-github-v02-analise-estatica.png) |
| E10 | Falha intermédia da pipeline por cobertura insuficiente | [11c-pipeline-v02-quality-gate.png](Evidências/11c-pipeline-v02-quality-gate.png) |

## 6. Repositórios

- V01: https://github.com/8230664/qs-g06-v01
- V02: https://github.com/8230664/qs-g06-v02

## 7. Conclusão

A matriz de rastreabilidade permite estabelecer a correspondência entre os requisitos definidos, a implementação, os mecanismos de validação e os artefactos desenvolvidos.

A versão V02 apresenta 31 testes unitários executados com sucesso, uma cobertura global de linhas de 59,07% e ausência de violações das regras configuradas no Checkstyle e no PMD.

A validação automatizada é complementada pela execução manual da aplicação e pela inspeção do código-fonte. A classe AplicacaoFeiraVinhos não possui cobertura automatizada, pelo que a cobertura global obtida não representa a validação exaustiva de todas as funcionalidades e condições possíveis.