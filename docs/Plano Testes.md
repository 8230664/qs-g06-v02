# Plano de Testes

## 1. Introdução

O presente plano de testes foi elaborado retrospetivamente no âmbito do trabalho de Qualidade de Software da aplicação Feira de Vinhos.

O documento define a estratégia de testes, as ferramentas utilizadas e os critérios de aceitação estabelecidos para a validação da versão V02 da aplicação.

## 2. Objetivos

Os principais objetivos do plano de testes são:

- Verificar o funcionamento das funcionalidades implementadas.
- Validar os cálculos financeiros realizados pela aplicação.
- Verificar o comportamento perante dados inválidos e situações excecionais.
- Confirmar que as refatorações efetuadas na V02 não comprometem as funcionalidades existentes.
- Aumentar a cobertura dos testes unitários relativamente à V01.
- Garantir o cumprimento dos critérios de qualidade definidos para o projeto.

## 3. Estratégia de testes

A estratégia adotada combina testes unitários automatizados, testes funcionais manuais, análise estática e verificação da cobertura de código.

### 3.1. Testes unitários automatizados

Os testes unitários foram desenvolvidos em Java, utilizando JUnit, e encontram-se na diretoria `src/test/java/pt/feiravinhos`.

Na V01 existiam três testes unitários. Na V02 foram acrescentados 28 testes, totalizando 31 testes unitários.

| Classe de testes | Componente testada | Número de testes |
|---|---|---:|
| CalculadoraResultadosTest | Cálculos financeiros, totais, saldos e percentagens | 9 |
| GestorFinanceiroTest | Registo, validação, listagem, filtragem e pesquisa de movimentos | 9 |
| RelatorioFinanceiroTest | Geração de resumos, listagens e interpretação do saldo financeiro | 13 |
| **Total** | | **31** |

Foram consideradas situações de funcionamento normal, situações limite e situações excecionais, nomeadamente:

- Cálculo de totais de receitas e despesas.
- Cálculo de saldos positivos, negativos e equilibrados.
- Cálculo da percentagem de despesas face às receitas.
- Tratamento de listas sem movimentos.
- Registo de movimentos válidos.
- Rejeição de valores negativos e tipos de movimento nulos.
- Proteção da coleção interna de movimentos.
- Filtragem por tipo e categoria.
- Pesquisa por descrição.
- Geração de resumos e listagens financeiras.
- Interpretação do saldo em diferentes situações financeiras.
- Rejeição de contagens negativas.

### 3.2. Testes funcionais manuais

A validação manual foi realizada através da execução da aplicação na consola, permitindo verificar funcionalidades cuja interação com o utilizador não é diretamente abrangida pelos testes unitários.

| ID | Cenário de teste | Resultado esperado | Resultado observado |
|---|---|---|---|
| TM01 | Executar a aplicação | Apresentação do menu principal e do resumo financeiro. | Conforme |
| TM02 | Executar a simulação de utilização | Registo de quatro movimentos, com receitas de 850 EUR, despesas de 300 EUR e saldo de 550 EUR. | Conforme |
| TM03 | Listar todos os movimentos após a simulação | Apresentação dos quatro movimentos registados. | Conforme |
| TM04 | Filtrar movimentos pelo tipo RECEITA | Apresentação exclusiva dos dois movimentos de receita da simulação. | Conforme |
| TM05 | Consultar indicadores financeiros após a simulação | Apresentação do resumo financeiro e da percentagem de despesas de 35,29%. | Conforme |
| TM06 | Executar novamente a simulação | Impedir a duplicação dos movimentos de exemplo. | Conforme |
| TM07 | Introduzir uma opção inválida no menu | Apresentação de uma mensagem informativa, mantendo a aplicação em funcionamento. | Conforme |
| TM08 | Registar uma receita adicional de 150 EUR | Receitas de 1000 EUR, despesas de 300 EUR e saldo de 700 EUR. | Conforme |
| TM09 | Registar uma despesa adicional de 50 EUR | Receitas de 1000 EUR, despesas de 350 EUR e saldo de 650 EUR. | Conforme |

Os cenários apresentados correspondem às verificações manuais realizadas durante a validação da V02.

### 3.3. Testes de regressão

Após as alterações efetuadas na V02, foram executados os testes unitários existentes e realizadas verificações manuais das funcionalidades da aplicação.

O objetivo consistiu em verificar que as correções e refatorações efetuadas não introduziram regressões nos comportamentos abrangidos pelos testes.

Os três testes unitários originalmente existentes na V01 foram mantidos e complementados com novos testes.

### 3.4. Análise estática

A análise estática foi realizada através das ferramentas Checkstyle e PMD, permitindo identificar problemas relacionados com as regras de programação configuradas no projeto.

Após a correção dos problemas identificados na V01, as ferramentas foram novamente executadas na V02 para verificar a ausência de violações das regras configuradas.

### 3.5. Cobertura de código

A cobertura dos testes unitários foi medida através do JaCoCo.

O critério estabelecido consiste em obter uma cobertura global de linhas do código de produção igual ou superior a 50%.

A cobertura foi analisada globalmente e individualmente por classe, permitindo identificar as componentes menos abrangidas pelos testes automatizados.

### 3.6. Integração contínua

Foi utilizada uma pipeline GitHub Actions para executar automaticamente os testes e os controlos de qualidade do projeto.

A pipeline utiliza o perfil Maven `github`, através do seguinte comando:

```bash
mvn --batch-mode -Pgithub clean verify
```

A execução deve terminar com falha caso algum dos critérios de qualidade configurados não seja cumprido.

## 4. Ferramentas utilizadas

| Ferramenta | Finalidade |
|---|---|
| Java 17 | Linguagem e ambiente de execução da aplicação e dos testes. |
| IntelliJ IDEA | Desenvolvimento, execução e validação local da aplicação. |
| JUnit | Desenvolvimento e execução de testes unitários automatizados. |
| Maven | Gestão de dependências, compilação, execução dos testes e controlos de qualidade. |
| JaCoCo | Medição da cobertura de código e verificação do limite mínimo exigido. |
| Checkstyle | Verificação das regras de estilo e organização do código configuradas. |
| PMD | Deteção de problemas de qualidade do código através de análise estática. |
| Git | Controlo de versões e registo das alterações efetuadas. |
| GitHub | Alojamento dos repositórios e acompanhamento do histórico do projeto. |
| GitHub Actions | Automatização da compilação, dos testes e dos controlos de qualidade. |

## 5. Critérios de aceitação

| ID | Critério de aceitação | Método de verificação |
|---|---|---|
| CA01 | A aplicação deve compilar e executar corretamente. | Maven e execução manual. |
| CA02 | Todos os testes unitários devem ser executados sem falhas nem erros. | JUnit e Maven. |
| CA03 | A cobertura global de linhas do código de produção deve ser igual ou superior a 50%. | JaCoCo. |
| CA04 | Não devem existir violações das regras configuradas no Checkstyle. | Checkstyle. |
| CA05 | Não devem existir violações das regras configuradas no PMD. | PMD. |
| CA06 | Os problemas identificados no inventário da V01 devem ser corrigidos na V02. | Inspeção do código e comparação com o inventário de problemas. |
| CA07 | Os cenários de validação funcional manual definidos devem apresentar os resultados esperados. | Execução da aplicação na consola. |
| CA08 | A pipeline GitHub Actions deve terminar com sucesso quando todos os controlos de qualidade forem cumpridos. | GitHub Actions. |
| CA09 | A pipeline deve terminar com falha quando algum dos controlos de qualidade configurados não for cumprido. | Inspeção da configuração e verificação das execuções da pipeline. |

## 6. Resultados obtidos

### 6.1. Comparação entre a V01 e a V02

| Indicador | V01 | V02 |
|---|---:|---:|
| Testes unitários | 3 | 31 |
| Falhas nos testes unitários | 0 | 0 |
| Erros nos testes unitários | 0 | 0 |
| Cobertura global de linhas | 22,69% | 59,07% |
| Violações Checkstyle | 2 | 0 |
| Violações PMD | 1 | 0 |
| Resultado da pipeline | Falha | Sucesso |

A cobertura global de linhas aumentou 36,38 pontos percentuais entre a V01 e a V02, ultrapassando o limite mínimo exigido em 9,07 pontos percentuais.

### 6.2. Verificação dos critérios de aceitação

| Critério | Resultado obtido | Estado |
|---|---|---|
| CA01 | Compilação e execução bem-sucedidas. | Cumprido |
| CA02 | 31 testes executados sem falhas nem erros. | Cumprido |
| CA03 | Cobertura global de linhas de 59,07%. | Cumprido |
| CA04 | Zero violações Checkstyle. | Cumprido |
| CA05 | Zero violações PMD. | Cumprido |
| CA06 | Correção dos 14 problemas identificados. | Cumprido |
| CA07 | Resultados conformes nos nove cenários manuais apresentados. | Cumprido |
| CA08 | Pipeline GitHub Actions concluída com sucesso. | Cumprido |
| CA09 | Falha observada por cobertura insuficiente e restantes mecanismos de falha verificados através da configuração. | Verificação por execução e inspeção |

### 6.3. Limitações da validação

A cobertura global obtida não representa uma cobertura exaustiva de todas as funcionalidades e condições possíveis.

A classe AplicacaoFeiraVinhos não apresenta cobertura automatizada, tendo a interação com a consola sido parcialmente validada através de testes manuais.

A falha da pipeline por cobertura insuficiente foi observada durante o desenvolvimento. Não foram realizadas execuções específicas destinadas a provocar individualmente falhas de testes unitários ou violações de Checkstyle e PMD na versão final.

## 7. Rastreabilidade e evidências

A correspondência entre os requisitos, os testes realizados e os artefactos desenvolvidos encontra-se documentada na matriz de rastreabilidade.

Documentos e evidências associados:

- [Requisitos funcionais e não funcionais](Requisitos.md)
- [Matriz de rastreabilidade](Matriz%20Rastreabilidade.md)
- [Inventário de problemas](analise-estatica-inventario-problemas.md)
- [Código dos testes unitários](../src/test/java/pt/feiravinhos)
- [Execução da aplicação V02](Evidências/07-execucao-v02.png)
- [Resultados dos testes unitários](Evidências/13b-quality-gate-local-v02-testes.png)
- [Resultados Checkstyle](Evidências/08-checkstyle-v02.png)
- [Resultados PMD](Evidências/09-pmd-v02.png)
- [Cobertura global JaCoCo](Evidências/12-jacoco-v02-final.png)
- [Cobertura JaCoCo por classe](Evidências/12b-jacoco-v02-por-classe.png)
- [Quality Gate local](Evidências/13b-quality-gate-local-v02.png)
- [Pipeline GitHub Actions bem-sucedida](Evidências/14-pipeline-github-v02.png)

## 8. Conclusão

A estratégia de testes adotada permitiu verificar os comportamentos abrangidos pelos testes unitários e pelos cenários de validação manual, bem como avaliar a qualidade do código da aplicação Feira de Vinhos.

A V02 apresenta 31 testes unitários executados com sucesso, uma cobertura global de linhas de 59,07% e ausência de violações das regras configuradas no Checkstyle e no PMD.

A execução bem-sucedida da pipeline GitHub Actions confirma o cumprimento dos controlos de qualidade automatizados configurados no projeto.