package br.cesupa.armazem;

import br.cesupa.armazem.model.Sistema;
import br.cesupa.armazem.model.Usuario;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    private static Stage palco;
    private static Sistema sistema = new Sistema();
    private static Usuario usuarioLogado;

    @Override
    public void start(Stage stage) {
        palco = stage;
        try {
            sistema.carregar();
        } catch (RuntimeException e) {
            erro(e.getMessage());
        }
        trocarTela("login.fxml", "Login");
        palco.show();
    }

    // Carrega um arquivo FXML da pasta resources/view e mostra na janela principal
    public static void trocarTela(String fxml, String titulo) {
        try {
            Parent tela = FXMLLoader.load(App.class.getResource("/view/" + fxml));
            Scene cena = new Scene(tela);
            cena.getStylesheets().add(App.class.getResource("/view/estilo.css").toExternalForm());
            palco.setScene(cena);
            palco.setTitle("Projeto Armazém - " + titulo);
            palco.centerOnScreen();
        } catch (IOException e) {
            throw new RuntimeException("Erro ao abrir a tela " + fxml, e);
        }
    }

    public static Sistema getSistema() {
        return sistema;
    }

    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    public static void setUsuarioLogado(Usuario usuario) {
        usuarioLogado = usuario;
    }

    // ---------- Mensagens com Alert ----------

    public static void erro(String mensagem) {
        new Alert(Alert.AlertType.ERROR, mensagem).showAndWait();
    }

    public static void info(String mensagem) {
        new Alert(Alert.AlertType.INFORMATION, mensagem).showAndWait();
    }

    public static boolean confirmar(String mensagem) {
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION, mensagem);
        return alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }
}
