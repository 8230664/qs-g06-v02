# Identificação dos Atores e Use Cases

## 1. Introdução

Este documento identifica os atores e descreve os Use Cases
do sistema de gestão financeira da Feira de Vinhos.

A identificação foi realizada retrospetivamente, tendo por base
as funcionalidades disponibilizadas pela versão V02 da aplicação.

## 2. Identificação dos Atores

| ID | Ator | Descrição |
|---|---|---|
| A01 | Utilizador | Pessoa responsável pela utilização da aplicação, pelo registo de movimentos financeiros e pela consulta dos resultados financeiros da Feira de Vinhos. |

O utilizador é o único ator identificado, interagindo com o sistema
através de um menu na consola.

## 3. Identificação dos Use Cases

| ID | Use Case | Ator | Requisitos associados |
|---|---|---|---|
| UC01 | Registar receita | A01 | RF01, RF09 |
| UC02 | Registar despesa | A01 | RF02, RF09 |
| UC03 | Listar todos os movimentos | A01 | RF03 |
| UC04 | Filtrar movimentos por tipo | A01 | RF04 |
| UC05 | Consultar resumo financeiro | A01 | RF05 |
| UC06 | Consultar indicadores financeiros | A01 | RF06 |
| UC07 | Executar simulação de utilização | A01 | RF07 |
| UC08 | Sair da aplicação | A01 | RF08 |

## 4. Descrição dos Use Cases

### UC01 — Registar receita

- **Ator:** Utilizador.
- **Objetivo:** Registar uma receita financeira.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O utilizador seleciona a opção 1 do menu.
2. O utilizador introduz a descrição da receita.
3. O sistema apresenta as categorias disponíveis para receitas.
4. O utilizador introduz a categoria e o valor.
5. O sistema valida os dados e atribui a data atual ao movimento.
6. O sistema regista a receita e apresenta uma mensagem de sucesso.

**Fluxo alternativo:** Se os dados introduzidos forem inválidos,
o sistema apresenta uma mensagem de erro e regressa ao menu.

**Pós-condição:** A receita encontra-se registada e o resumo
financeiro reflete o novo movimento.

**Requisitos associados:** RF01, RF09.

### UC02 — Registar despesa

- **Ator:** Utilizador.
- **Objetivo:** Registar uma despesa financeira.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O utilizador seleciona a opção 2 do menu.
2. O utilizador introduz a descrição da despesa.
3. O sistema apresenta as categorias disponíveis para despesas.
4. O utilizador introduz a categoria e o valor.
5. O sistema valida os dados e atribui a data atual ao movimento.
6. O sistema regista a despesa e apresenta uma mensagem de sucesso.

**Fluxo alternativo:** Se os dados introduzidos forem inválidos,
o sistema apresenta uma mensagem de erro e regressa ao menu.

**Pós-condição:** A despesa encontra-se registada e o resumo
financeiro reflete o novo movimento.

**Requisitos associados:** RF02, RF09.

### UC03 — Listar todos os movimentos

- **Ator:** Utilizador.
- **Objetivo:** Consultar todos os movimentos financeiros registados.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O utilizador seleciona a opção 3 do menu.
2. O sistema obtém os movimentos financeiros registados.
3. O sistema apresenta a lista com a data, o tipo, a categoria,
   a descrição e o valor de cada movimento.

**Fluxo alternativo:** Caso não existam movimentos registados,
o sistema apresenta uma mensagem informativa.

**Pós-condição:** A informação é apresentada sem alterar
os movimentos registados.

**Requisito associado:** RF03.

### UC04 — Filtrar movimentos por tipo

- **Ator:** Utilizador.
- **Objetivo:** Consultar movimentos financeiros de um determinado tipo.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O utilizador seleciona a opção 4 do menu.
2. O sistema solicita o tipo de movimento.
3. O utilizador introduz RECEITA ou DESPESA.
4. O sistema filtra os movimentos pelo tipo indicado.
5. O sistema apresenta os movimentos encontrados.

**Fluxos alternativos:**

- Caso não existam movimentos correspondentes, o sistema apresenta
  uma mensagem informativa.
- Caso o tipo introduzido seja inválido, o sistema apresenta
  uma mensagem de erro e regressa ao menu.

**Pós-condição:** Os movimentos correspondentes ao tipo selecionado
são apresentados, sem alterar os registos existentes.

**Requisito associado:** RF04.

### UC05 — Consultar resumo financeiro

- **Ator:** Utilizador.
- **Objetivo:** Consultar a situação financeira atual da Feira de Vinhos.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O sistema obtém os movimentos financeiros registados.
2. O sistema calcula o total das receitas e das despesas.
3. O sistema calcula o saldo financeiro.
4. O sistema apresenta automaticamente o resumo financeiro no menu.

**Fluxo alternativo:** Caso não existam movimentos registados,
os totais e o saldo apresentados são iguais a zero.

**Pós-condição:** O utilizador tem acesso à situação financeira atual,
sem alterar os movimentos registados.

**Requisito associado:** RF05.

**Observação:** Este Use Case ocorre automaticamente durante
a apresentação do menu, não correspondendo a uma opção independente.

### UC06 — Consultar indicadores financeiros

- **Ator:** Utilizador.
- **Objetivo:** Consultar os indicadores financeiros da Feira de Vinhos.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O utilizador seleciona a opção 5 do menu.
2. O sistema obtém os movimentos financeiros registados.
3. O sistema apresenta o resumo financeiro.
4. O sistema calcula a percentagem das despesas face às receitas.
5. O sistema apresenta a percentagem com duas casas decimais.

**Fluxos alternativos:**

- Caso não existam receitas nem despesas, a percentagem é igual a zero.
- Caso existam despesas sem receitas, o sistema informa que
  não é possível calcular a percentagem.

**Pós-condição:** Os indicadores financeiros são apresentados,
sem alterar os movimentos registados.

**Requisito associado:** RF06.

### UC07 — Executar simulação de utilização

- **Ator:** Utilizador.
- **Objetivo:** Experimentar a aplicação utilizando dados de exemplo.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O utilizador seleciona a opção 6 do menu.
2. O sistema verifica se a simulação já foi executada.
3. O sistema regista duas receitas e duas despesas de exemplo.
4. O sistema assinala a simulação como executada.
5. O sistema apresenta a lista de movimentos.
6. O sistema apresenta o resumo e os indicadores financeiros.

**Fluxo alternativo:** Caso a simulação já tenha sido executada
durante a mesma execução da aplicação, o sistema informa o utilizador
e apresenta os movimentos e indicadores existentes, sem duplicar
os movimentos de exemplo.

**Pós-condição:** Os quatro movimentos de exemplo encontram-se
registados, sem duplicação decorrente de novas execuções da simulação.

**Requisito associado:** RF07.

### UC08 — Sair da aplicação

- **Ator:** Utilizador.
- **Objetivo:** Terminar a utilização da aplicação.
- **Precondição:** A aplicação encontra-se em execução.

**Fluxo principal:**

1. O utilizador seleciona a opção 0 do menu.
2. O sistema apresenta uma mensagem de despedida.
3. O sistema termina a execução da aplicação.

**Fluxo alternativo:** Não aplicável.

**Pós-condição:** A execução da aplicação encontra-se terminada.

**Requisito associado:** RF08.

## 5. Funcionalidades Internas

Os requisitos RF10, RF11 e RF12 correspondem a funcionalidades
implementadas nas componentes internas da aplicação:

- Filtragem de movimentos por tipo e categoria.
- Pesquisa de movimentos por descrição.
- Interpretação do saldo financeiro.

Estas funcionalidades não são representadas como Use Cases
independentes, uma vez que não estão diretamente disponíveis
através do menu da consola.

## 6. Diagrama de Use Cases

A representação gráfica dos atores, Use Cases e respetivas
associações encontra-se no seguinte documento:

[Diagrama de Use Cases](Diagramas/Diagrama%20Use%20Cases.md)