# OrderFlow — Design Patterns com Java

![OrderFlow: Pedidos e estratégias de pagamento; diagrama ilustrativo do fluxo](docs/cover.svg)

[![Java Tests](https://github.com/Liken77/orderflow-design-patterns/actions/workflows/java-tests.yml/badge.svg)](https://github.com/Liken77/orderflow-design-patterns/actions/workflows/java-tests.yml)

> **Portfólio | Java 17 · POO · Design Patterns · JUnit**
>
> Simulação de pedidos que demonstra a aplicação de padrões de projeto em um problema pequeno e verificável.

## Tour técnico rápido

| Para avaliar | Onde começar |
|---|---|
| Fluxo principal | [Main](src/main/java/br/com/liken/orderflow/Main.java) |
| Orquestração | [OrderFacade](src/main/java/br/com/liken/orderflow/facade/OrderFacade.java) |
| Extensibilidade | [PaymentStrategy](src/main/java/br/com/liken/orderflow/strategy/PaymentStrategy.java) |
| Testes de comportamento | [OrderFacadeTest](src/test/java/br/com/liken/orderflow/facade/OrderFacadeTest.java) |

**Escopo:** 3 padrões, 3 estratégias de pagamento e 3 classes de teste.

Projeto desenvolvido para o desafio de Design Patterns com Java da DIO. A aplicação simula a finalização de pedidos com diferentes formas de pagamento e demonstra, de maneira simples, os padrões Singleton, Strategy e Facade.

## Objetivo

O objetivo do projeto é aplicar padrões de projeto em um fluxo fácil de entender:

1. o cliente realiza um pedido;
2. a Facade valida os dados e coordena a operação;
3. a estratégia de pagamento escolhida processa o valor;
4. a configuração do sistema é acessada por uma única instância.

```mermaid
flowchart TD
    A[Main] --> B[OrderFacade]
    B --> C[SystemConfiguration]
    B --> D[PaymentStrategy]
    D --> E[PIX, cartão ou boleto]
```

## Padrões utilizados

| Padrão | Implementação | Responsabilidade |
|---|---|---|
| Singleton | `SystemConfiguration` | Mantém uma única instância da configuração da aplicação |
| Strategy | `PaymentStrategy` | Permite trocar a forma de pagamento sem alterar o fluxo do pedido |
| Facade | `OrderFacade` | Oferece uma interface simples para validar e finalizar pedidos |

### Singleton

`SystemConfiguration` possui construtor privado e disponibiliza uma única instância estática. Dessa forma, todas as partes da aplicação acessam a mesma configuração.

```java
var first = SystemConfiguration.getInstance();
var second = SystemConfiguration.getInstance();

System.out.println(first == second); // true
```

### Strategy

`PaymentStrategy` define o contrato comum das formas de pagamento. PIX, cartão e boleto implementam comportamentos próprios sem criar uma sequência de `if` dentro do pedido.

```java
PaymentStrategy payment = new PixPayment();
PaymentResult result = payment.pay(new BigDecimal("250.00"));
```

Uma nova forma de pagamento pode ser adicionada criando outra implementação da interface, sem modificar a Facade.

### Facade

`OrderFacade` centraliza a validação do cliente e do valor, acessa a configuração e chama a estratégia selecionada. O `Main` precisa conhecer apenas a operação `finishOrder`.

```java
orderFacade.finishOrder(
        "Pedro",
        new BigDecimal("250.00"),
        new PixPayment());
```

## Formas de pagamento

- PIX: confirma o pagamento imediatamente;
- cartão: autoriza o pagamento no cartão;
- boleto: gera o boleto e informa que o pagamento está pendente.

Os valores são representados com `BigDecimal` para evitar imprecisões de ponto flutuante em operações monetárias.

## Estrutura do projeto

```text
src
├── main/java/br/com/liken/orderflow
│   ├── Main.java
│   ├── facade
│   │   └── OrderFacade.java
│   ├── singleton
│   │   └── SystemConfiguration.java
│   └── strategy
│       ├── BankSlipPayment.java
│       ├── CardPayment.java
│       ├── PaymentResult.java
│       ├── PaymentStrategy.java
│       └── PixPayment.java
└── test/java/br/com/liken/orderflow
    ├── facade
    ├── singleton
    └── strategy
```

## Tecnologias

- Java 17;
- Gradle Wrapper;
- JUnit 6;
- Git e GitHub Actions.

## Como executar

Clone o repositório e entre na pasta:

```bash
git clone https://github.com/Liken77/orderflow-design-patterns.git
cd orderflow-design-patterns
```

No Linux ou macOS:

```bash
./gradlew run
```

No Windows:

```powershell
./gradlew.bat run
```

## Exemplo de execução

```text
=== OrderFlow ===
Cliente: Pedro
Valor do pedido: R$ 250,00
Forma de pagamento: PIX
Pagamento aprovado e confirmado via PIX.
Pedido finalizado com sucesso.

=== OrderFlow ===
Cliente: Maria
Valor do pedido: R$ 399,90
Forma de pagamento: CARTÃO
Pagamento autorizado no cartão.
Pedido finalizado com sucesso.

Singleton reutilizado: true
```

## Testes

Os testes verificam:

- a reutilização da instância do Singleton;
- o comportamento das três estratégias de pagamento;
- a possibilidade de adicionar outra estratégia;
- as validações de cliente e valor da Facade.

Execute com:

```bash
./gradlew test
```

O relatório HTML será gerado em `build/reports/tests/test/index.html`.

## Aprendizados

Durante o projeto, pratiquei como separar comportamentos que podem variar, reduzir o acoplamento entre classes e simplificar o acesso a um fluxo com várias etapas. Também ficou mais claro que um padrão deve resolver um problema do código, e não ser usado apenas para aumentar a quantidade de classes.

## Limitações e próximos passos

Este é um simulador de console: não realiza cobranças, não integra gateways, não armazena pedidos e não possui interface web. Um próximo passo possível seria separar a saída de console da regra de negócio e criar testes para arredondamento monetário e valores próximos de zero.


## Autor

Desenvolvido por Pedro Henrique Andrade durante o desafio [Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework](https://www.dio.me/projects/explorando-padroes-de-projetos-na-pratica-com-java) da DIO.

Projeto de referência: [`digitalinnovationone/lab-padroes-projeto-java`](https://github.com/digitalinnovationone/lab-padroes-projeto-java).
