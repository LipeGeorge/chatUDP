# Java UDP P2P Chat 💬

Um sistema de chat Peer-to-Peer (P2P) simples desenvolvido em Java, utilizando o protocolo **UDP** e **Multithreading** para permitir o envio e recebimento simultâneo de mensagens via terminal.

## 📋 Sobre o Projeto

Este projeto foi desenvolvido como um exercício prático para compreender conceitos fundamentais de redes e concorrência em Java. O sistema permite que duas instâncias (terminais) troquem mensagens em tempo real na mesma máquina (localhost) através de portas definidas pelo usuário.

### Tecnologias e Conceitos Utilizados
* **Java (JDK)**
* **java.net (Networking):** `DatagramSocket`, `DatagramPacket`, `InetAddress`.
* **Multithreading:** Interface `Runnable` e classe `Thread` para rodar o envio e recebimento em paralelo.
* **UDP Protocol:** Comunicação sem conexão (connectionless).

## ⚙️ Estrutura do Código

O projeto é dividido em três classes principais seguindo o princípio de responsabilidade única:

1.  **`App.java`**: A classe principal. Responsável por ler os argumentos da linha de comando (portas) e iniciar as Threads.
2.  **`Receiver.java`**: Implementa `Runnable`. Fica em loop infinito "ouvindo" uma porta específica e imprimindo as mensagens recebidas.
3.  **`Sender.java`**: Implementa `Runnable`. Lê a entrada do teclado do usuário e envia os pacotes para o IP/Porta de destino.

## 🚀 Como Executar

### Pré-requisitos
* Ter o [Java JDK](https://www.oracle.com/java/technologies/downloads/) instalado.

### Passo a Passo

1.  **Compile os arquivos:**
    Abra o terminal na pasta do projeto e execute:
    ```bash
    javac *.java
    ```

2.  **Inicie o Terminal 1 (Usuário A):**
    Este terminal vai "ouvir" na porta **8000** e "falar" para a porta **8001**.
    ```bash
    java App 8000 8001
    ```

3.  **Inicie o Terminal 2 (Usuário B):**
    Abra um **novo** terminal. Este vai "ouvir" na porta **8001** e "falar" para a porta **8000** (cruzado).
    ```bash
    java App 8001 8000
    ```

4.  **Converse!**
    Digite qualquer mensagem em um dos terminais e pressione `Enter`. A mensagem aparecerá instantaneamente no outro terminal.
