Projeto de conclusão de módulo

Módulo 1 - Curso de Java
Nivelamento de Lógica de Programação e OO
Professor Vinícius Conceição

Proposta do projeto disponível na pasta raiz:
Projeto_Final_Urna_Eletrônica.pdf

Projeto desenvolvido em Java puro

Aplicação do aprendizado:

Orientação a objetos
Entrada e saída do sistema
Formatação
Operações
Controle de Fluxo de execução com condicionais
Uso de pacotes e recursos
Erros e Exceções
Tipos de aplicações obrigatórias para o projeto:
-uso de classes e encapsulamento
-herança e polimorfismo
-classe abstrata
-enum
-interface
-record
-array
-switch expression e text blocks

Fluxo da aplicação
1. Usuário acessa menu principal 
2. Escolhe votar em Prefeito ou Vereador 
3. Digita número, branco ou nulo 
4. Confirma ou corrige voto 
5. Urna registra voto 
6. Apuração mostra resultados com percentuais

ESTRUTURA
C:.
└───UrnaEletronica
    ├───.vscode
    ├───bin
    │   ├───enums
    │   ├───interfaces
    │   ├───models
    │   └───urna
    ├───lib
    └───src
        ├───enums
        ├───interfaces
        ├───models
        └───urna

COMANDOS ESCONDIDOS - PARA O DESENVOLVEDOR
É possível digitar os comandos a seguir durante a votação:
APURAR
mostra a apuração para ambos os cargos
FIM
digitar a palavra "FIM" finaliza o programa e limpa os votos. 
