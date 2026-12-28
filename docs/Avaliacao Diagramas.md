# Avaliação da Necessidade de Outros Diagramas

## 1. Introdução

No âmbito da elaboração retrospetiva do plano de qualidade da aplicação Feira de Vinhos, foi avaliada a necessidade de desenvolver diagramas adicionais para complementar a documentação do sistema.

## 2. Diagramas elaborados

Foram elaborados dois diagramas UML:

- **Diagrama de Use Cases:** representa a interação entre o utilizador e as funcionalidades disponibilizadas pela aplicação.
- **Diagrama de classes:** representa a estrutura interna da aplicação, identificando as classes, os atributos, os métodos, as enumerações e as respetivas relações.

Ambos os diagramas foram elaborados em PlantUML, integrado em ficheiros Markdown.

## 3. Avaliação de diagramas adicionais

| Diagrama | Utilidade | Avaliação da necessidade |
|---|---|---|
| Diagrama de sequência | Representar a interação entre objetos durante a execução de uma funcionalidade. | Não considerado necessário, dada a reduzida complexidade das interações entre as classes. |
| Diagrama de atividades | Representar os fluxos de execução e os pontos de decisão das funcionalidades. | Não considerado necessário, uma vez que os principais fluxos estão descritos na documentação dos Use Cases. |
| Diagrama de estados | Representar os diferentes estados de um objeto e as respetivas transições. | Não considerado necessário, uma vez que a aplicação não apresenta ciclos de vida complexos dos objetos. |
| Diagrama de instalação | Representar a distribuição física dos componentes do sistema. | Não considerado necessário, uma vez que a aplicação é executada localmente através da consola e não possui uma arquitetura distribuída. |

## 4. Conclusão

Considerando a dimensão, a estrutura e a complexidade da aplicação Feira de Vinhos, concluiu-se que o diagrama de Use Cases e o diagrama de classes são suficientes para representar as principais funcionalidades e a organização interna do sistema.

A elaboração de diagramas adicionais não foi considerada necessária, uma vez que não acrescentaria informação essencial à compreensão da aplicação no contexto deste trabalho.

## 5. Referências

- [Diagrama de Use Cases](Diagramas/Diagrama%20Use%20Cases.md)
- [Diagrama de classes](Diagramas/Diagrama%20Classes.md)
- [Requisitos funcionais e não funcionais](Requisitos.md)
- [Atores e Use Cases](Atores%20Use%20Cases.md)