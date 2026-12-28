# Requisitos Funcionais e Não Funcionais

## 1. Introdução

Este documento identifica os requisitos funcionais e não funcionais
do sistema de gestão financeira da Feira de Vinhos.

Os requisitos foram elaborados retrospetivamente, tendo por base
as funcionalidades da aplicação e os critérios de qualidade
estabelecidos no enunciado do trabalho prático.

## 2. Requisitos Funcionais

Os requisitos funcionais descrevem as funcionalidades que o sistema
deve disponibilizar.

| ID | Designação | Descrição |
|---|---|---|
| RF01 | Registar receitas | O sistema deve permitir registar receitas, indicando a descrição, a categoria e o valor, atribuindo automaticamente a data do registo. |
| RF02 | Registar despesas | O sistema deve permitir registar despesas, indicando a descrição, a categoria e o valor, atribuindo automaticamente a data do registo. |
| RF03 | Listar movimentos | O sistema deve permitir consultar todos os movimentos financeiros registados, apresentando a data, o tipo, a categoria, a descrição e o valor. |
| RF04 | Filtrar movimentos por tipo | O sistema deve permitir consultar apenas os movimentos do tipo RECEITA ou DESPESA. |
| RF05 | Consultar resumo financeiro | O sistema deve apresentar automaticamente o total das receitas, o total das despesas e o saldo financeiro no menu principal. |
| RF06 | Consultar indicadores financeiros | O sistema deve permitir consultar o resumo financeiro e a percentagem das despesas face às receitas, indicando quando esta percentagem não pode ser calculada. |
| RF07 | Executar simulação de utilização | O sistema deve permitir inserir quatro movimentos financeiros de exemplo e consultar os respetivos resultados, impedindo a duplicação dos movimentos da simulação durante a mesma execução. |
| RF08 | Sair da aplicação | O sistema deve permitir ao utilizador terminar a execução da aplicação através do menu. |
| RF09 | Validar movimentos financeiros | O sistema deve validar os dados obrigatórios, garantir que os valores são positivos e verificar a compatibilidade entre a categoria e o tipo de movimento. |
| RF10 | Filtrar movimentos por tipo e categoria | A componente de gestão financeira deve permitir filtrar movimentos simultaneamente pelo tipo e pela categoria. |
| RF11 | Pesquisar movimentos por descrição | A componente de gestão financeira deve permitir pesquisar movimentos pela descrição, ignorando diferenças entre maiúsculas e minúsculas e espaços nas extremidades do termo de pesquisa. |
| RF12 | Interpretar o saldo financeiro | A componente de relatórios deve permitir interpretar o saldo financeiro tendo em consideração o seu valor e as contagens de movimentos e receitas. |

Os requisitos RF10, RF11 e RF12 correspondem a funcionalidades
implementadas nas classes internas da aplicação, não estando
diretamente disponíveis como opções do menu da consola.

## 3. Requisitos Não Funcionais

Os requisitos não funcionais descrevem as características de qualidade
e as restrições técnicas que o sistema deve respeitar.

| ID | Designação | Descrição |
|---|---|---|
| RNF01 | Usabilidade | A aplicação deve disponibilizar um menu textual na consola, com opções identificáveis e mensagens informativas. |
| RNF02 | Robustez | A aplicação deve tratar entradas inválidas e erros de operação através de mensagens informativas, permitindo continuar a utilização do menu. |
| RNF03 | Precisão dos cálculos | Os cálculos financeiros devem utilizar BigDecimal. Os valores monetários apresentados e a percentagem das despesas devem ser arredondados a duas casas decimais. |
| RNF04 | Encapsulamento | Os atributos das entidades devem ser protegidos contra alterações externas indevidas e as coleções internas não devem ser diretamente modificáveis através dos métodos de consulta. |
| RNF05 | Manutenibilidade | O código deve apresentar uma organização modular, responsabilidades bem definidas, nomes coerentes e boas práticas de programação. |
| RNF06 | Qualidade do código | O código deve respeitar as regras de análise estática configuradas no Checkstyle e no PMD, sem apresentar violações dessas regras. |
| RNF07 | Testabilidade | O projeto deve possuir testes unitários automatizados que validem o comportamento das suas funcionalidades. |
| RNF08 | Cobertura de testes | A cobertura global de linhas do código de produção deve ser igual ou superior a 50%, medida através do JaCoCo. |
| RNF09 | Portabilidade | O projeto deve utilizar Java 17 e Maven, evitando dependências de caminhos absolutos específicos de uma máquina. |
| RNF10 | Controlo de versões | O projeto deve utilizar o GitHub para gerir o código-fonte, a documentação e o histórico de alterações. |
| RNF11 | Integração contínua | O projeto deve possuir um pipeline GitHub Actions que execute automaticamente os testes unitários e os controlos de qualidade através do perfil Maven github. |
| RNF12 | Quality Gate | O pipeline deve terminar com falha caso existam testes unitários com falhas, cobertura inferior ao mínimo exigido ou violações das regras configuradas de análise estática. |

## 4. Rastreabilidade

Os identificadores atribuídos aos requisitos permitem estabelecer
a ligação entre os requisitos, os Use Cases, as classes,
os testes e os restantes artefactos desenvolvidos.

Estas relações serão documentadas na matriz de rastreabilidade
do projeto.
