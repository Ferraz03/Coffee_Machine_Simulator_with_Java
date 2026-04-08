# Coffee Machine Simulator (Java)

## 📌 Descrição
Este projeto é um simulador de uma máquina de café funcional desenvolvido em Java. Ele gerencia recursos limitados e permite que o utilizador interaja com a máquina através de comandos no terminal.

## 🛠️ Arquitetura do Projeto
O sistema está dividido em duas classes principais no diretório `src/`:

1.  **`CoffeeMachine.java`**: Contém a lógica de negócio.
    * **Atributos**: Gerencia as quantidades de `water`, `milk`, `coffee beans`, `cups`, `money` e o contador `cupsMade`.
    * **Métodos**:
        * `buy()`: Lógica para preparar café e verificar recursos.
        * `fill()`: Reposição de insumos.
        * `take()`: Simula a retirada do dinheiro acumulado.
        * `remaining()`: Exibe o estado atual dos recursos.
        * `clean()`: Reseta o contador de copos para permitir novas compras.

2.  **`Main.java`**: O ponto de entrada da aplicação.
    * Implementa um loop `while (true)` que mantém o programa rodando até o comando `exit`.
    * Utiliza um `switch` para direcionar os comandos do utilizador para os métodos da classe `CoffeeMachine`.

## 🚀 Funcionalidades
Complete as descrições abaixo para exercitar a lógica do seu código:

* **Comprar Café (`buy`)**: Permite escolher entre Espresso, Latte e Cappuccino.
    * *Desafio:* O que acontece se a máquina não tiver água suficiente para um Espresso? (Verifique a linha 24 de `CoffeeMachine.java`).
* **Abastecer (`fill`)**: O utilizador insere quantidades para somar aos recursos atuais.
* **Retirar Dinheiro (`take`)**: Zera o saldo da máquina e informa o valor retirado.
* **Estado da Máquina (`remaining`)**: Mostra o inventário atual.
* **Limpeza (`clean`)**: Após ____ cafés preparados, a máquina exige limpeza. (Verifique a condição na linha 13 de `Main.java`).

## 💻 Como Executar
1. Certifique-se de ter o JDK 23 instalado (conforme configurado no seu `misc.xml`).
2. Compile os arquivos:
   ```bash
   javac src/*.java -d out
   ```
3. Execute:
   ```bash
   java -cp out Main
   ```
