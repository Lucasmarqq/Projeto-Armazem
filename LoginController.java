package br.cesupa.armazem.controller;

import br.cesupa.armazem.App;
import br.cesupa.armazem.model.GerenteArmazem;
import br.cesupa.armazem.model.Usuario;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML private TextField txtEmail;
    @FXML private PasswordField txtSenha;

    @FXML
    private void entrar() {
        try {
            Usuario usuario = App.getSistema().login(txtEmail.getText(), txtSenha.getText());
            App.setUsuarioLogado(usuario);
            if (usuario instanceof GerenteArmazem) {
                App.trocarTela("gerente.fxml", "Gerente");
            } else {
                App.trocarTela("cliente.fxml", "Cliente");
            }
        } catch (IllegalArgumentException e) {
            App.erro(e.getMessage());
        }
    }

    @FXML
    private void abrirCadastro() {
        App.trocarTela("cadastro.fxml", "Cadastro");
    }
}
