
# Sistema de Notificações

## Sobre o projeto

Sistema de notificações desenvolvido em Java como atividade prática do módulo de Interfaces do curso de Desenvolvimento Back-End Java da EBAC.

## Problema que o projeto resolve

Em aplicações reais, como plataformas de e-commerce, sistemas de cadastro e serviços digitais, é comum que usuários precisem receber notificações por diferentes canais de comunicação, como e-mail, SMS e WhatsApp.

Quando a lógica de negócio depende diretamente de uma implementação específica de notificação, a inclusão ou substituição de um canal pode exigir alterações nas classes responsáveis pelo cadastro dos usuários.

Esse alto acoplamento dificulta a manutenção, a expansão do sistema, a reutilização do código e a realização de testes.

## Solução proposta

O projeto utiliza uma interface chamada Notificador para estabelecer um contrato comum entre diferentes canais de comunicação.

A classe UsuarioService recebe uma implementação dessa interface por meio de injeção de dependência via construtor, permitindo que o canal de notificação seja escolhido externamente.

Dessa forma, novas implementações podem ser adicionadas sem modificar a lógica de cadastro dos usuários.

## Funcionalidades

- Simulação de cadastro de usuários.
- Envio simulado de notificações por e-mail.
- Envio simulado de notificações por SMS.
- Envio simulado de notificações por WhatsApp.
- Seleção do canal de notificação por injeção de dependência.

## Conceitos aplicados

- Programação orientada a objetos.
- Interfaces.
- Polimorfismo.
- Encapsulamento.
- Sobrescrita de métodos.
- Upcasting.
- Injeção de dependência.
- Inversão de controle.
- Baixo acoplamento.
- Princípio da inversão de dependência (SOLID).

## Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

## Estrutura do projeto

    src/
    ├── Main.java
    ├── Notificador.java
    ├── EmailNotificador.java
    ├── SmsNotificador.java
    ├── WhatsappNotificador.java
    └── UsuarioService.java

## Como executar

### Pré-requisitos

- JDK 17 ou superior.
- Git.
- IntelliJ IDEA ou outra IDE compatível com Java.

### Clonando o repositório

    git clone https://github.com/AndreRocksz/sistema-de-notificacoes.git

    cd sistema-de-notificacoes

### Executando pelo IntelliJ IDEA

1. Abra o projeto no IntelliJ IDEA.
2. Configure o JDK, caso necessário.
3. Marque a pasta src como Sources Root, caso necessário.
4. Abra o arquivo Main.java.
5. Execute o método main.

### Executando pelo terminal

    javac -encoding UTF-8 -d out src/*.java

    java -cp out Main

## Exemplo de saída

    Usuário João registrado.
    E-mail enviado: Bem-vindo João!

    Usuário Pedro registrado.
    SMS enviado: Bem-vindo Pedro!

    Usuário Maria registrado.
    WhatsApp enviado: Bem-vindo Maria!

## Observações

O envio de notificações é simulado por meio do console. O projeto não realiza integrações com serviços externos de comunicação e não utiliza banco de dados.

## Autor

André Franco da Rocha

GitHub: https://github.com/AndreRocksz
