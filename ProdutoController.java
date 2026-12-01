package br.cesupa.armazem.controller;

import br.cesupa.armazem.App;
import br.cesupa.armazem.model.Alimento;
import br.cesupa.armazem.model.Armazem;
import br.cesupa.armazem.model.Bebida;
import br.cesupa.armazem.model.Eletronico;
import br.cesupa.armazem.model.Produto;
import br.cesupa.armazem.model.ProdutoPerecivel;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

// Formulário de cadastro e edição de produtos
public class ProdutoController {

    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtNome;
    @FXML private TextField txtDescricao;
    @FXML private TextField txtPreco;
    @FXML private TextField txtPeso;
    @FXML private TextField txtQuantidade;
    @FXML private TextField txtMinimo;
    @FXML private TextField txtTempo;

    // campos de perecível
    @FXML private VBox painelPerecivel;
    @FXML private DatePicker dpValidade;
    @FXML private TextField txtTemperatura;
    // campos de alimento
    @FXML private VBox painelAlimento;
    @FXML private TextField txtCategoria;
    @FXML private CheckBox chkOrganico;
    // campos de bebida
    @FXML private VBox painelBebida;
    @FXML private TextField txtVolume;
    @FXML private CheckBox chkAlcoolica;
    // campos de eletrônico
    @FXML private VBox painelEletronico;
    @FXML private ComboBox<Integer> cbVoltagem;
    @FXML private TextField txtGarantia;

    private Armazem armazem;
    private Produto produtoEditado; // null quando for um produto novo

    @FXML
    private void initialize() {
        cbTipo.getItems().addAll("Alimento", "Bebida", "Eletrônico");
        cbVoltagem.getItems().addAll(110, 220);
        cbTipo.setOnAction(e -> mostrarCampos());
        cbTipo.setValue("Alimento");
        mostrarCampos();
    }

    // Mostra só os campos do tipo escolhido
    private void mostrarCampos() {
        String tipo = cbTipo.getValue();
        mostrar(painelPerecivel, tipo.equals("Alimento") || tipo.equals("Bebida"));
        mostrar(painelAlimento, tipo.equals("Alimento"));
        mostrar(painelBebida, tipo.equals("Bebida"));
        mostrar(painelEletronico, tipo.equals("Eletrônico"));
        if (cbTipo.getScene() != null && cbTipo.getScene().getWindow() != null) {
            cbTipo.getScene().getWindow().sizeToScene();
        }
    }

    private void mostrar(VBox painel, boolean visivel) {
        painel.setVisible(visivel);
        painel.setManaged(visivel);
    }

    // Chamado pelo GerenteController antes de abrir a janela
    public void carregar(Armazem armazem, Produto produto) {
        this.armazem = armazem;
        this.produtoEditado = produto;
        if (produto == null) {
            return;
        }
        cbTipo.setValue(produto.getTipo());
        cbTipo.setDisable(true);
        mostrarCampos();
        txtNome.setText(produto.getNome());
        txtDescricao.setText(produto.getDescricao());
        txtPreco.setText(String.valueOf(produto.getPrecoUnitario()));
        txtPeso.setText(String.valueOf(produto.getPeso()));
        txtQuantidade.setText(String.valueOf(produto.getQuantidadeEstoque()));
        txtMinimo.setText(String.valueOf(produto.getEstoqueMinimo()));
        txtTempo.setText(String.valueOf(produto.getTempoSeparacao()));

        // downcast só para preencher os campos específicos de cada tipo
        if (produto instanceof ProdutoPerecivel p) {
            dpValidade.setValue(p.getDataValidade());
            txtTemperatura.setText(String.valueOf(p.getTemperaturaConservacao()));
        }
        if (produto instanceof Alimento a) {
            txtCategoria.setText(a.getCategoria());
            chkOrganico.setSelected(a.isOrganico());
        } else if (produto instanceof Bebida b) {
            txtVolume.setText(String.valueOf(b.getVolumeMl()));
            chkAlcoolica.setSelected(b.isAlcoolica());
        } else if (produto instanceof Eletronico e) {
            cbVoltagem.setValue(e.getVoltagem());
            txtGarantia.setText(String.valueOf(e.getGarantiaMeses()));
        }
    }

    @FXML
    private void salvar() {
        try {
            Produto produto = criarProduto();
            if (produtoEditado == null) {
                armazem.adicionarProduto(produto);
            } else {
                armazem.atualizarProduto(produtoEditado.getCodigo(), produto);
            }
            fechar();
        } catch (NumberFormatException e) {
            App.erro("Preencha os campos numéricos corretamente.");
        } catch (IllegalArgumentException e) {
            App.erro(e.getMessage());
        }
    }

    // Cria o objeto pelo construtor, que faz as validações (RN01)
    private Produto criarProduto() {
        String nome = txtNome.getText();
        String descricao = txtDescricao.getText();
        double preco = lerDouble(txtPreco);
        double peso = lerDouble(txtPeso);
        int quantidade = Integer.parseInt(txtQuantidade.getText().trim());
        int minimo = Integer.parseInt(txtMinimo.getText().trim());
        int tempo = Integer.parseInt(txtTempo.getText().trim());

        switch (cbTipo.getValue()) {
            case "Alimento":
                return new Alimento(nome, descricao, preco, peso, quantidade, minimo, tempo,
                        dpValidade.getValue(), lerDouble(txtTemperatura),
                        txtCategoria.getText(), chkOrganico.isSelected());
            case "Bebida":
                return new Bebida(nome, descricao, preco, peso, quantidade, minimo, tempo,
                        dpValidade.getValue(), lerDouble(txtTemperatura),
                        Integer.parseInt(txtVolume.getText().trim()), chkAlcoolica.isSelected());
            default:
                if (cbVoltagem.getValue() == null) {
                    throw new IllegalArgumentException("Escolha a voltagem.");
                }
                return new Eletronico(nome, descricao, preco, peso, quantidade, minimo, tempo,
                        cbVoltagem.getValue(), Integer.parseInt(txtGarantia.getText().trim()));
        }
    }

    // aceita vírgula ou ponto como separador decimal
    private double lerDouble(TextField campo) {
        return Double.parseDouble(campo.getText().trim().replace(",", "."));
    }

    @FXML
    private void fechar() {
        ((Stage) cbTipo.getScene().getWindow()).close();
    }
}
