# Diagrama de Use Cases

## Sistema Feira de Vinhos

O diagrama representa as funcionalidades disponibilizadas pelo sistema
de gestão financeira da Feira de Vinhos e a interação do utilizador
com as mesmas.

```plantuml
@startuml

left to right direction

actor "Utilizador" as U

rectangle "Sistema Feira de Vinhos" {

    usecase "Registar receita" as UC01
    usecase "Registar despesa" as UC02
    usecase "Listar todos os movimentos" as UC03
    usecase "Filtrar movimentos por tipo" as UC04
    usecase "Consultar resumo financeiro" as UC05
    usecase "Consultar indicadores financeiros" as UC06
    usecase "Executar simulação de utilização" as UC07
    usecase "Sair da aplicação" as UC08

}

U -- UC01
U -- UC02
U -- UC03
U -- UC04
U -- UC05
U -- UC06
U -- UC07
U -- UC08

@enduml
```

O utilizador é o único ator identificado, interagindo com o sistema
através de um menu na consola.

O resumo financeiro é apresentado automaticamente durante a
utilização do menu.
