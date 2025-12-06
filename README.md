# Desafio Técnico: Calculadora de Pedidos em Java

> Usei o ChatGPT para gerar os requisitos deste desafio e me desafiar a aplicar os conceitos aprendidos no Bootcamp da DIO, praticando Java na prática.

## Sobre o projeto
Este projeto é um exercício de Java que demonstra conhecimentos básicos da linguagem, incluindo:

- Tipos de dados (`int`, `double`, `String`)
- Operadores aritméticos (`+`, `-`, `*`, `/`)
- Leitura de dados com `Scanner`
- Estrutura de métodos e retorno de valores
- Escopo de variáveis
- Condicionais (`if` / `else`)

O objetivo é criar uma aplicação de console que leia informações de pedidos de clientes, faça cálculos e exiba resultados de forma clara e organizada.

---

## Funcionalidades

1. **Entrada de dados**
   - Nome do cliente
   - Quantidade de produtos
   - Preço de cada produto

2. **Processamento**
   - Calcula o total do pedido
   - Aplica desconto baseado no valor total:
     - 5% se total ≥ R$500
     - 10% se total ≥ R$1000
   - Calcula o valor final a pagar

3. **Saída**
   - Nome do cliente
   - Total antes do desconto
   - Valor do desconto aplicado
   - Total final a pagar

---

## Métodos utilizados

- `calcularTotal(double[] precos, int[] quantidades) : double`  
  Calcula o valor total do pedido somando os produtos multiplicando preço por quantidade.

- `calcularDesconto(double total) : double`  
  Aplica o desconto correto baseado no valor total.

---

