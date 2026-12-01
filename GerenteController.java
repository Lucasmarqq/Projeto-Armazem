package br.cesupa.armazem.controller;

import br.cesupa.armazem.App;
import br.cesupa.armazem.model.Armazem;
import br.cesupa.armazem.model.GerenteArmazem;
import br.cesupa.armazem.model.Produto;
import br.cesupa.armazem.model.ProdutoPerecivel;
import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class GerenteController {

    @FXML private Label lblUsuario;

    // Dados do armazém
    @FXML private TextField txtNomeArmazem;
    @FXML private TextField txtRua;
    @FXML private TextField txtNumero;
    @FXML private TextField txtCidade;
    @FXML private TextField txtCapacidade;
    @FXML private Label lblOcupacao;

    // Produtos
    @FXML private TableView<Produto> tabelaProdutos;
    @FXML private TableColumn<Produto, Integer> colCodigo;
    @FXML private TableColumn<Produto, String> colTipo;
    @FXML private TableColumn<Produto, String> colNome;
    @FXML private TableColumn<Produto, Double> colPreco;
    @FXML private TableColumn<Produto, Integer> colEstoque;
    @FXML private TableColumn<Produto, Integer> colMinimo;
    @FXML private TableColumn<Produto, String> colValidade;
    @FXML private TableColumn<Produto, String> colSituacao;
    @FXML private TextArea txtDetalhes;

    private GerenteArmazem gerente;

    @FXML
    private void initialize() {
        gerente = (GerenteArmazem) App.getUsuarioLogado(); // downcast
        lblUsuario.setText(gerente.getNome());

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colNome.setCellValueFactory(new PropertyValueFactory<>("nome"));
        colPreco.setCellValueFactory(new PropertyValueFactory<>("precoUnitario"));
        colEstoque.setCellValueFactory(new PropertyValueFactory<>("quantidadeEstoque"));
        colMinimo.setCellValueFactory(new PropertyValueFactory<>("estoqueMinimo"));
        colSituacao.setCellValueFactory(new PropertyValueFactory<>("situacao"));
        // instanceof apenas para mostrar a validade, que só existe nos perecíveis
        colValidade.setCellValueFactory(c -> {
            if (c.getValue() instanceof ProdutoPerecivel perecivel) {
                return new SimpleStringProperty(perecivel.getDataValidade().toString());
            }
            return new SimpleStringProperty("-");
        });

        // Destaque dos alertas: vencido em vermelho, estoque baixo em amarelo (RN04)
        tabelaProdutos.setRowFactory(t -> new TableRow<>() {
            @Override
            protected void updateItem(Produto produto, boolean vazio) {
                super.updateItem(produto, vazio);
                getStyleClass().removeAll("vencido", "estoque-baixo");
                if (produto != null && produto.isVencido()) {
                    getStyleClass().add("vencido");
                } else if (produto != null && produto.isEstoqueBaixo()) {
                    getStyleClass().add("estoque-baixo");
                }
            }
        });

        // Polimorfismo: cada tipo de produto exibe seus próprios detalhes
        tabelaProdutos.getSelectionModel().selectedItemProperty().addListener((obs, antigo, novo) -> {
            if (novo != null) {
                txtDetalhes.setText(novo.exibirDetalhes());
            }
        });

        atualizarTela();
    }

    private void atualizarTela() {
        Armazem armazem = gerente.getArmazem();
        if (armazem == null) {
            lblOcupacao.setText("Cadastre o armazém para adicionar produtos.");
            return;
        }
        txtNomeArmazem.setText(armazem.getNome());
        txtRua.setText(armazem.getEndereco().getRua());
        txtNumero.setText(String.valueOf(armazem.getEndereco().getNumero()));
        txtCidade.setText(armazem.getEndereco().getCidade());
        txtCapacidade.setText(String.valueOf(armazem.getCapacidadeMaxima()));
        lblOcupacao.setText(String.format("Ocupado: %.2f kg de %.2f kg (disponível: %.2f kg)",
                armazem.getPesoOcupado(), armazem.getCapacidadeMaxima(), armazem.getEspacoDisponivel()));

        tabelaProdutos.getItems().setAll(armazem.listarProdutos());
        tabelaProdutos.refresh();
    }

    @FXML
    private void salvarArmazem() {
        try {
            String nome = txtNomeArmazem.getText();
            String rua = txtRua.getText();
            int numero = Integer.parseInt(txtNumero.getText());
            String cidade = txtCidade.getText();
            double capacidade = Double.parseDouble(txtCapacidade.getText().replace(",", "."));

            if (gerente.getArmazem() == null) {
                Armazem armazem = new Armazem(nome, rua, numero, cidade, capacidade);
                App.getSistema().cadastrarArmazem(gerente, armazem);
            } else {
                Armazem armazem = gerente.getArmazem();
                armazem.setNome(nome);
                armazem.getEndereco().setRua(rua);
                armazem.getEndereco().setNumero(numero);
                armazem.getEndereco().setCidade(cidade);
                armazem.setCapacidadeMaxima(capacidade);
            }
            App.info("Dados do armazém atualizados. Clique em Salvar para gravar.");
            atualizarTela();
        } catch (NumberFormatException e) {
            App.erro("Número e capacidade devem ser números.");
        } catch (IllegalArgumentException e) {
            App.erro(e.getMessage());
        }
    }

    @FXML
    private void novoProduto() {
        abrirFormulario(null);
    }

    @FXML
    private void editarProduto() {
        Produto produto = tabelaProdutos.getSelectionModel().getSelectedItem();
        if (produto == null) {
            App.erro("Selecione um produto.");
            return;
        }
        abrirFormulario(produto);
    }

    // Abre o formulário de produto em uma janela separada
    private void abrirFormulario(Produto produto) {
        if (gerente.getArmazem() == null) {
            App.erro("Cadastre o armazém primeiro.");
            return;
        }
        try {
            FXMLLoader loader = new FXMLLoader(App.class.getResource("/view/produto.fxml"));
            Scene cena = new Scene(loader.load());
            ProdutoController controller = loader.getController();
            controller.carregar(gerente.getArmazem(), produto);

            Stage janela = new Stage();
            janela.setTitle(produto == null ? "Novo produto" : "Editar produto");
            janela.initModality(Modality.APPLICATION_MODAL);
            janela.setScene(cena);
            janela.showAndWait();
            atualizarTela();
        } catch (Exception e) {
            App.erro("Erro ao abrir o formulário: " + e.getMessage());
        }
    }

    @FXML
    private void removerProduto() {
        Produto produto = tabelaProdutos.getSelectionModel().getSelectedItem();
        if (produto == null) {
            App.erro("Selecione um produto.");
            return;
        }
        if (App.confirmar("Remover " + produto.getNome() + "?")) {
            gerente.getArmazem().removerProduto(produto.getCodigo());
            txtDetalhes.clear();
            atualizarTela();
        }
    }

    @FXML
    private void reabastecerProduto() {
        Produto produto = tabelaProdutos.getSelectionModel().getSelectedItem();
        if (produto == null) {
            App.erro("Selecione um produto.");
            return;
        }
        TextInputDialog dialogo = new TextInputDialog();
        dialogo.setHeaderText("Quantas unidades de " + produto.getNome() + "?");
        String texto = dialogo.showAndWait().orElse(null);
        if (texto == null) {
            return;
        }
        try {
            int quantidade = Integer.parseInt(texto);
            if (produto instanceof ProdutoPerecivel perecivel) {
                // perecível: pede também a validade do novo lote
                TextInputDialog dialogoData = new TextInputDialog();
                dialogoData.setHeaderText("Validade do novo lote (dd/mm/aaaa):");
                String data = dialogoData.showAndWait().orElse(null);
                if (data == null) {
                    return;
                }
                LocalDate validade = LocalDate.parse(data, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                gerente.getArmazem().reabastecerProduto(perecivel, quantidade, validade);
            } else {
                gerente.getArmazem().reabastecerProduto(produto, quantidade);
            }
            atualizarTela();
        } catch (NumberFormatException e) {
            App.erro("Digite um número inteiro.");
        } catch (IllegalArgumentException e) {
            App.erro(e.getMessage());
        } catch (Exception e) {
            App.erro("Data inválida. Use o formato dd/mm/aaaa.");
        }
    }

    @FXML
    private void salvar() {
        try {
            App.getSistema().salvar();
            App.info("Alterações salvas!");
        } catch (RuntimeException e) {
            App.erro(e.getMessage());
        }
    }

    @FXML
    private void sair() {
        App.trocarTela("login.fxml", "Login");
    }
}
