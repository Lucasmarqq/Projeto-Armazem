package br.cesupa.armazem;

import javafx.application.Application;

import java.util.Locale;

// Classe de inicialização: permite rodar o projeto direto pela IDE (botão Run)
public class Main {

    public static void main(String[] args) {
        Locale.setDefault(Locale.forLanguageTag("pt-BR"));
        Application.launch(App.class, args);
    }
}
