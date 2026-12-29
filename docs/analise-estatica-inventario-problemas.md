# Inventário dos problemas de qualidade de software

Este documento apresenta os problemas de qualidade identificados
na versão v01 e as soluções implementadas para a versão v02.

Os problemas identificados por inspeção manual são
explicitamente assinalados.

| ID | Localização na v01 | Problema concreto | Ferramenta / regra | Solução na v02 | Justificação |
|---|---|---|---|---|---|
| QS-01 | AplicacaoFeiraVinhos.java | Utilização de import java.util.* | Checkstyle / AvoidStarImport | Substituir por importações explícitas. | Melhorar a legibilidade e identificar as dependências utilizadas. |
| QS-02 | GestorFinanceiro.java - registarMovimento() | Estrutura if sem chavetas. | Checkstyle / NeedBraces | Adicionar chavetas ao bloco condicional. | Melhorar a clareza e reduzir o risco de erros em futuras alterações. |
| QS-03 | GestorFinanceiro.java - pesquisarDescricao(), linha 57 | Reatribuição do parâmetro termo. | PMD / AvoidReassigningParameters | Utilizar uma variável local para guardar o termo normalizado. | Preservar o parâmetro original e melhorar a legibilidade do método. |
| QS-04 | MovimentoFinanceiro.java - atributo valor | Atributo público e modificável. | Inspeção manual | Declarar o atributo como private final. | Garantir o encapsulamento e impedir alterações que contornem as validações. |
| QS-05 | FeiraVinhos.java - getMovimentos() | Exposição direta da lista interna de movimentos. | Inspeção manual | Devolver uma cópia não modificável da lista. | Proteger a integridade dos dados e o encapsulamento da classe. |
| QS-06 | FeiraVinhos.java - imports | Importação não utilizada de java.time.LocalTime. | Inspeção manual | Remover a importação desnecessária. | Melhorar a legibilidade e eliminar código desnecessário. |
| QS-07 | CalculadoraResultados.java - totalPorTipo() | Variável local TOTAL_movimentos não respeita a convenção camelCase. | Inspeção manual | Renomear para totalMovimentos. | Melhorar a legibilidade e respeitar as convenções Java. |
| QS-08 | RelatorioFinanceiro.java - gerar_resumo() | Nome do método não respeita a convenção camelCase. | Inspeção manual | Renomear para gerarResumo e atualizar as referências. | Garantir consistência na nomenclatura dos métodos. |
| QS-09 | RelatorioFinanceiro.java - constante TEXTO_Cabecalho | Nomenclatura da constante inconsistente. | Inspeção manual | Renomear para TEXTO_CABECALHO. | Respeitar as convenções Java aplicáveis às constantes. |
| QS-10 | RelatorioFinanceiro.java - formatarTituloNaoUtilizado() | Método privado nunca utilizado. | Inspeção manual | Remover o método não utilizado. | Eliminar código morto e facilitar a manutenção. |
| QS-11 | CalculadoraResultados.java - calcularSaldo() e percentagemDespesas() | Variáveis locais redundantes utilizadas apenas no retorno. | Inspeção manual | Devolver diretamente o resultado das operações. | Simplificar o código sem alterar o comportamento. |
| QS-12 | GestorFinanceiro.java - filtrarPorTipoECategoria() | Condições if aninhadas desnecessariamente. | Inspeção manual | Combinar as condições através do operador &&. | Reduzir o aninhamento e melhorar a legibilidade. |
| QS-13 | RelatorioFinanceiro.java - interpretarSaldo() | Estrutura condicional extensa e complexa. | Inspeção manual | Simplificar a lógica condicional, preservando os resultados. | Melhorar a manutenibilidade e facilitar os testes unitários. |
| QS-14 | AplicacaoFeiraVinhos.java - executar() | Método extenso que concentra várias responsabilidades. | Inspeção manual | Extrair a apresentação do menu e o tratamento das opções para métodos próprios. | Melhorar a modularidade, legibilidade e manutenibilidade. |

## Cobertura inicial de testes

- Testes unitários executados: 3.
- Falhas e erros: 0.
- Cobertura global de linhas: 22,69% (54 de 238 linhas).
- Cobertura mínima exigida: 50%.

As soluções identificadas foram implementadas e validadas na versão v02.


## Reforço das regras de análise estática na V02

Durante a revisão final da V02, foram ampliadas as configurações de análise estática, mantendo todas as regras inicialmente fornecidas.

| Ferramenta | Regra acrescentada | Problema associado |
|---|---|---|
| Checkstyle | `LocalVariableName` | QS-07 |
| Checkstyle | `MethodName` | QS-08 |
| Checkstyle | `ConstantName` | QS-09 |
| PMD | `UnusedPrivateMethod` | QS-10 |

Estas regras foram acrescentadas após a correção dos problemas identificados na V01, com o objetivo de prevenir a sua reintrodução.

A configuração final contempla cinco regras Checkstyle e duas regras PMD. A execução de `mvn -Pgithub clean verify`, realizada em 29/12/2026, confirmou os seguintes resultados:

- 31 testes unitários executados com sucesso;
- Cobertura global de linhas de 59,07%;
- Zero violações Checkstyle;
- Zero violações PMD;
- BUILD SUCCESS.

### Evidências da validação

- [Relatório Checkstyle com regras ampliadas](Evidências/15-checkstyle-v02-regras-ampliadas.png)
- [Relatório PMD com regras ampliadas](Evidências/16-pmd-v02-regras-ampliadas.png)
- [Resultados dos testes unitários](Evidências/17-quality-gate-final-testes.png)
- [Validação do Quality Gate](Evidências/17b-quality-gate-final.png)