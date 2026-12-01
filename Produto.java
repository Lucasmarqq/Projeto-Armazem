package br.cesupa.armazem.model;

import java.io.Serializable;

// Classe abstrata base de todos os produtos
public abstract class Produto implements Serializable {

    private int codigo; // gerado pelo Armazem (RN02)
    private String nome;
    private String descricao;
    private double precoUnitario;
    private double peso;
    private int quantidadeEstoque;
    private int estoqueMinimo;
    private int tempoSeparacao; // minutos por unidade

    public Produto() {
    }

    public Produto(String nome, String descricao, double precoUnitario, double peso,
                   int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao) {
        setNome(nome);
        setDescricao(descricao);
        setPrecoUnitario(precoUnitario);
        setPeso(peso);
        setQuantidadeEstoque(quantidadeEstoque);
        setEstoqueMinimo(estoqueMinimo);
        setTempoSeparacao(tempoSeparacao);
    }

    // Cada tipo de produto calcula sua taxa (RN05)
    public abstract double calcularTaxaManuseio();

    public abstract String exibirDetalhes();

    public abstract String getTipo();

    public void reabastecer(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        quantidadeEstoque += quantidade;
    }

    // Usado pelo Pedido ao finalizar a compra
    public void baixarEstoque(int quantidade) {
        if (quantidade > quantidadeEstoque) {
            throw new IllegalArgumentException("Estoque insuficiente de " + nome + ".");
        }
        quantidadeEstoque -= quantidade;
    }

    public double getPesoTotal() {
        return peso * quantidadeEstoque;
    }

    public boolean isEstoqueBaixo() {
        return quantidadeEstoque <= estoqueMinimo;
    }

    // Produto durável não vence; ProdutoPerecivel sobrescreve este método
    public boolean isVencido() {
        return false;
    }

    public String getSituacao() {
        if (isVencido()) {
            return "VENCIDO";
        } else if (isEstoqueBaixo()) {
            return "ESTOQUE BAIXO";
        }
        return "OK";
    }

    // Parte comum dos detalhes, reaproveitada pelas subclasses
    protected String detalhesGerais() {
        return "Código: " + codigo
                + "\nTipo: " + getTipo()
                + "\nNome: " + nome
                + "\nDescrição: " + descricao
                + "\nPreço: R$ " + String.format("%.2f", precoUnitario)
                + "\nTaxa de manuseio: R$ " + String.format("%.2f", calcularTaxaManuseio())
                + "\nPeso: " + peso + " kg"
                + "\nEstoque: " + quantidadeEstoque + " (mínimo " + estoqueMinimo + ")"
                + "\nSeparação: " + tempoSeparacao + " min/unidade";
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().length() < 3) {
            throw new IllegalArgumentException("O nome deve ter no mínimo 3 caracteres.");
        }
        this.nome = nome.trim();
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao == null ? "" : descricao;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        if (precoUnitario <= 0) {
            throw new IllegalArgumentException("O preço deve ser maior que zero.");
        }
        this.precoUnitario = precoUnitario;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }
        this.peso = peso;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        if (quantidadeEstoque < 0) {
            throw new IllegalArgumentException("A quantidade em estoque não pode ser negativa.");
        }
        this.quantidadeEstoque = quantidadeEstoque;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
        if (estoqueMinimo < 0) {
            throw new IllegalArgumentException("O estoque mínimo não pode ser negativo.");
        }
        this.estoqueMinimo = estoqueMinimo;
    }

    public int getTempoSeparacao() {
        return tempoSeparacao;
    }

    public void setTempoSeparacao(int tempoSeparacao) {
        if (tempoSeparacao <= 0) {
            throw new IllegalArgumentException("O tempo de separação deve ser maior que zero.");
        }
        this.tempoSeparacao = tempoSeparacao;
    }

    @Override
    public String toString() {
        return nome;
    }
}
