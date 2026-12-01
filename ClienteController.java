package br.cesupa.armazem.controller;

import br.cesupa.armazem.App;
import br.cesupa.armazem.model.Armazem;
import br.cesupa.armazem.model.Cliente;
import br.cesupa.armazem.model.ItemPedido;
import br.cesupa.armazem.model.Pedido;
import br.cesupa.armazem.model.Produto;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class ClienteController {

    @FXML private Label lblUsuario;
    @FXML private ListView<Armazem> listaArmazens;

    @FXML private TableView<Produto> tabelaProdutos;
    @FXML private TableColumn<Produto, String> colNome;
    @FXML private TableColumn<Produto, String> colTipo;
    @FXML private TableColumn<Produto, Double> colPreco;
    @FXML private TableColumn<Produto, Integer> colEstoque;
    @FXML private TextField txtQuantidade;

    @FXML private TableView<ItemPedido> tabelaPedido;
    @FXML private TableColumn<ItemPedido, String> colItem;
    @FXML private TableColumn<ItemPedido, Integer> colQtd;
    @FXML private TableColumn<ItemPedido, String> colValor;
    @FXML private Label lblTotal;
    @FXML private Label lblTempo;
    @FXML private TextArea txtInstrucoes;

    private Cliente cliente;
    private Pedido pedido;

    @FXML
    private void initialize() {
        cliente = (Cliente) App.getUsuarioLogado();
        lblUsuario.setText(cliente.getNome());

        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("precoUnitario"));
        colEstoque.setCellValueFactory(new PropertyValueFactory<>("quantidadeEstoque"));

        colItem.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getProduto().getNome()));
        colQtd.setCellValueFactory(new PropertyValueFactory<>("quantidade"));
        colValor.setCellValueFactory(c ->
                new SimpleStringProperty(String.format("R$ %.2f", c.getValue().calcularValor())));

        listaArmazens.getItems().setAll(App.getSistema().getArmazens());
        listaArmazens.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                selecionarArmazem(novo);
            }
        });
    }

    // Ao trocar de armazém, começa um pedido novo
    private void selecionarArmazem(Armazem armazem) {
        pedido = new Pedido(cliente, armazem);
        tabelaProdutos.getItems().setAll(armazem.listarProdutosDisponiveis());
        atualizarPedido();
    }

    @FXML
    private void adicionarItem() {
        Produto produto = tabelaProdutos.getSelectionModel().getSelectedItem();
        if (pedido == null || produto == null) {
            App.erro("Escolha um armazém e um produto.");
            return;
        }
        try {
            int quantidade = Integer.parseInt(txtQuantidade.getText().trim());
            pedido.adicionarItem(produto, quantidade);
            atualizarPedido();
        } catch (NumberFormatException e) {
            App.erro("Digite uma quantidade válida.");
        } catch (IllegalArgumentException e) {
            App.erro(e.getMessage());
        }
    }

    @FXML
    private void removerItem() {
        ItemPedido item = tabelaPedido.getSelectionModel().getSelectedItem();
        if (item != null) {
            pedido.removerItem(item);
            atualizarPedido();
        }
    }

    // Mostra o total e o tempo de espera (RN08)
    private void atualizarPedido() {
        tabelaPedido.getItems().setAll(pedido.getItens());
        lblTotal.setText(String.format("R$ %.2f", pedido.calcularTotal()));
        lblTempo.setText(pedido.calcularTempoEspera() + " minutos");
        txtInstrucoes.setText(String.join("\n", pedido.listarInstrucoesManuseio()));
    }

    @FXML
    private void finalizarPedido() {
        if (pedido == null) {
            App.erro("Escolha um armazém.");
            return;
        }
        try {
            App.getSistema().finalizarPedido(pedido);
            App.info(String.format("Pedido finalizado!\nTotal: R$ %.2f\nTempo de espera: %d minutos",
                    pedido.calcularTotal(), pedido.calcularTempoEspera()));
            selecionarArmazem(pedido.getArmazem()); // novo pedido e lista atualizada
        } catch (IllegalStateException e) {
            App.erro(e.getMessage());
        }
    }

    @FXML
    private void sair() {
        App.trocarTela("login.fxml", "Login");
    }
}
