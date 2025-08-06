# 🛍️ Aplicação de Compras com Cartão de Crédito

Este é o projeto final do curso Java: Trabalhando com listas e coleções de dados da Alura. É uma aplicação Java feita para simular o uso de um cartão de crédito em compras, com foco na prática de conceitos básicos de programação orientada a objetos.

## 🚀 Funcionalidades

- Cadastro de produtos disponíveis
- Leitura do limite do cartão de crédito
- Realização de compras até que o limite seja atingido ou o usuário deseje parar
- Verificação de saldo antes de cada compra
- Listagem das compras realizadas em ordem crescente de valor

## 🧱 Tecnologias Utilizadas

- Java (JDK 17+ recomendado)
- Programação Orientada a Objetos (POO)
- Coleções (`ArrayList`)
- Classe `Comparator` para ordenação
- Scanner para entrada de dados

## 🧑‍💻 Como funciona

1. O programa inicia solicitando o limite do cartão.
2. Exibe os produtos disponíveis para compra.
3. O usuário digita o nome do produto que deseja comprar.
4. O sistema verifica se há saldo suficiente e realiza a compra, atualizando o saldo.
5. As compras são armazenadas e, ao final, exibidas em ordem crescente de preço.

## 📦 Estrutura do Projeto

```plaintext
├── src/
│   ├── Principal.java        // Classe principal do programa
│   └── Produtos.java         // Classe que representa os produtos disponíveis
├── README.md                 // Documentação do projeto
```

## ✅ Exemplo de execução

```
Digite o limite do cartão:
1000

+++++++++++++++++++++
Produtos Disponíveis:
Nome do produto: Camisa - Preço: R$200.00
Nome do produto: Calça - Preço: R$300.00
Nome do produto: Blusa - Preço: R$550.00
+++++++++++++++++++++

Digite a descrição da compra:
blusa
Compra Realizada!

...

compras Realizadas:
Camisa - 200.00
Calça - 300.00
Blusa - 550.00

Saldo do cartão: R$150.00
```

## 📚 Aprendizados

Esse projeto me ajudou a reforçar conceitos como:

- Encapsulamento
- Uso de listas e ordenação com `Comparator`
- Leitura de dados com `Scanner`
- Boas práticas na estruturação de código Java

