package br.cesupa.armazem.controller;

import br.cesupa.armazem.App;
import br.cesupa.armazem.model.Cliente;
import br.cesupa.armazem.model.GerenteArmazem;
import br.cesupa.armazem.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CadastroController {

    @FXML private TextField txtNome;
    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;
    @FXML private ComboBox<String> cbPerfil;

    @FXML
    private void initialize() {
        cbPerfil.getItems().addAll("Cliente", "Gerente do Armazém");
        cbPerfil.setValue("Cliente");
    }

    @FXML
    private void cadastrar() {
        try {
            Usuario usuario; // upcast
            if (cbPerfil.getValue().equals("Cliente")) {
                usuario = new Cliente(txtNome.getText(), txtEmail.getText(), txtSenha.getText());
            } else {
                usuario = new GerenteArmazem(txtNome.getText(), txtEmail.getText(), txtSenha.getText());
            }
            App.getSistema().cadastrarUsuario(usuario);
            App.info("Cadastro realizado! Faça login.");
            App.trocarTela("login.fxml", "Login");
        } catch (IllegalArgumentException e) {
            App.erro(e.getMessage());
        }
    }

    @FXML
    private void voltar() {
        App.trocarTela("login.fxml", "Login");
    }
}
