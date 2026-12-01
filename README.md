# Projeto Armazém

Sistema de gestão de armazém feito em Java com JavaFX para a disciplina **Programação 2** (CESUPA – Prof. Pedro Girotto).

**Equipe:** Lucas Marques, _(integrante 2)_, _(integrante 3)_

## Como executar

Requisitos: **JDK 17 ou superior** e **Maven** (o IntelliJ já vem com Maven).

**Terminal:**
```bash
mvn clean javafx:run
```

**IntelliJ:** abra a pasta do projeto, espere o Maven baixar as dependências e rode a classe `Main` (botão ▶). Se aparecer o erro *"JavaFX runtime components are missing"*, use o painel **Maven → Plugins → javafx → javafx:run**.

**Testes:** `mvn test`

## Login de teste

Na primeira execução o sistema cria dados de exemplo:

| Perfil | E-mail | Senha |
|---|---|---|
| Gerente | gerente@armazem.com | 123456 |
| Cliente | cliente@armazem.com | 123456 |

Os dados são salvos no arquivo `dados.dat`. Apague esse arquivo para voltar aos dados iniciais.

## Funcionalidades

**Gerente:** cadastra o armazém; cadastra, edita, remove e reabastece produtos; vê os produtos vencidos (vermelho) e com estoque baixo (amarelo); salva as alterações.

**Cliente:** escolhe um armazém, adiciona produtos ao pedido, vê o total e o tempo de espera e finaliza o pedido.

## Estrutura

```
src/main/java/br/cesupa/armazem/
├── Main.java, App.java    inicialização e troca de telas
├── model/                 classes do sistema (sem JavaFX)
└── controller/            controladores das telas
src/main/resources/view/   telas FXML e CSS
docs/diagrama-uml.md       diagrama de classes
```

## Telas

![Login](docs/telas/login.png)
![Gerente](docs/telas/gerente.png)
![Formulário de produto](docs/telas/form-bebida.png)
![Cliente](docs/telas/cliente.png)
