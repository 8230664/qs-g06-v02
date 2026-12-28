# Diagrama de Classes

## Sistema Feira de Vinhos

O diagrama representa a estrutura estática da versão V02 da aplicação,
identificando as classes, enumerações, atributos, métodos e relações
existentes no sistema.

```plantuml
@startuml

skinparam classAttributeIconSize 0
skinparam linetype ortho

class AplicacaoFeiraVinhos {
    - scanner : Scanner {readOnly}
    - gestor : GestorFinanceiro {readOnly}
    - relatorio : RelatorioFinanceiro {readOnly}
    - calculadora : CalculadoraResultados {readOnly}
    - simulacaoExecutada : boolean
    --
    + AplicacaoFeiraVinhos(scanner : Scanner)
    + {static} main(args : String[]) : void
    + executar() : void
    - apresentarMenu() : void
    - processarOpcao(opcao : String) : boolean
    - registarPeloMenu(tipo : TipoMovimento) : void
    - filtrarPeloMenu() : void
    - apresentarIndicadores() : void
    - simularUtilizacao() : void
}

class GestorFinanceiro {
    - feira : FeiraVinhos {readOnly}
    --
    + GestorFinanceiro(feira : FeiraVinhos)
    + registarMovimento(descricao : String, tipo : TipoMovimento, categoria : CategoriaMovimento, valor : BigDecimal, data : LocalDate) : void
    + listarTodos() : List<MovimentoFinanceiro>
    + filtrarPorTipo(tipo : TipoMovimento) : List<MovimentoFinanceiro>
    + filtrarPorTipoECategoria(tipo : TipoMovimento, categoria : CategoriaMovimento) : List<MovimentoFinanceiro>
    + pesquisarDescricao(termo : String) : List<MovimentoFinanceiro>
}

class FeiraVinhos {
    - nome : String {readOnly}
    - movimentos : List<MovimentoFinanceiro> {readOnly}
    --
    + FeiraVinhos(nome : String)
    + getNome() : String
    + adicionarMovimento(movimento : MovimentoFinanceiro) : void
    + getMovimentos() : List<MovimentoFinanceiro>
}

class MovimentoFinanceiro {
    - descricao : String {readOnly}
    - tipo : TipoMovimento {readOnly}
    - categoria : CategoriaMovimento {readOnly}
    - valor : BigDecimal {readOnly}
    - data : LocalDate {readOnly}
    --
    + MovimentoFinanceiro(descricao : String, tipo : TipoMovimento, categoria : CategoriaMovimento, valor : BigDecimal, data : LocalDate)
    + getDescricao() : String
    + getTipo() : TipoMovimento
    + getCategoria() : CategoriaMovimento
    + getValor() : BigDecimal
    + getData() : LocalDate
}

class CalculadoraResultados {
    + totalPorTipo(movimentos : List<MovimentoFinanceiro>, tipo : TipoMovimento) : BigDecimal
    + calcularSaldo(movimentos : List<MovimentoFinanceiro>) : BigDecimal
    + percentagemDespesas(movimentos : List<MovimentoFinanceiro>) : BigDecimal
}

class RelatorioFinanceiro {
    - {static} TEXTO_CABECALHO : String {readOnly}
    - calculadora : CalculadoraResultados {readOnly}
    --
    + RelatorioFinanceiro(calculadora : CalculadoraResultados)
    + gerarResumo(movimentos : List<MovimentoFinanceiro>) : String
    + gerarLista(movimentos : List<MovimentoFinanceiro>) : String
    + interpretarSaldo(saldo : BigDecimal, numeroMovimentos : int, numeroReceitas : int) : String
    - moeda(valor : BigDecimal) : String
}

enum TipoMovimento {
    RECEITA
    DESPESA
}

enum CategoriaMovimento {
    BILHETES
    ESPACOS
    PATROCINIOS
    INSTALACOES
    SEGURANCA
    LIMPEZA
    LOGISTICA
    --
    - tipo : TipoMovimento {readOnly}
    - CategoriaMovimento(tipo : TipoMovimento)
    + getTipoEsperado() : TipoMovimento
}

AplicacaoFeiraVinhos --> "1" GestorFinanceiro
AplicacaoFeiraVinhos --> "1" RelatorioFinanceiro
AplicacaoFeiraVinhos --> "1" CalculadoraResultados

GestorFinanceiro --> "1" FeiraVinhos
FeiraVinhos --> "0..*" MovimentoFinanceiro

RelatorioFinanceiro --> "1" CalculadoraResultados

MovimentoFinanceiro --> "1" TipoMovimento
MovimentoFinanceiro --> "1" CategoriaMovimento
CategoriaMovimento --> "1" TipoMovimento

GestorFinanceiro ..> MovimentoFinanceiro
CalculadoraResultados ..> MovimentoFinanceiro
CalculadoraResultados ..> TipoMovimento
RelatorioFinanceiro ..> MovimentoFinanceiro
RelatorioFinanceiro ..> TipoMovimento
AplicacaoFeiraVinhos ..> TipoMovimento
AplicacaoFeiraVinhos ..> CategoriaMovimento
AplicacaoFeiraVinhos ..> FeiraVinhos

@enduml
```

## Legenda

- `+` representa um membro público.
- `-` representa um membro privado.
- `readOnly` identifica atributos declarados como final.
- Os membros sublinhados representam elementos estáticos.
- As linhas contínuas representam associações.
- As linhas tracejadas representam dependências.
- A multiplicidade `1` representa exatamente uma instância.
- A multiplicidade `0..*` representa zero ou mais instâncias.

O diagrama inclui as seis classes e as duas enumerações existentes
na versão V02 do projeto.
