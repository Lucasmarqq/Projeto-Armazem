package br.cesupa.armazem.model;

import java.io.Serializable;

public class ItemPedido implements Serializable {

    private Produto produto; // agregação
    private int quantidade;

    public ItemPedido() {
    }

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        setQuantidade(quantidade);
    }

    // RN07: (preço + taxa de manuseio + embalagem especial) x quantidade
    public double calcularValor() {
        double valorUnitario = produto.getPrecoUnitario() + produto.calcularTaxaManuseio();
        if (produto instanceof Fragil fragil) {
            valorUnitario += fragil.getTaxaEmbalagemEspecial();
        }
        return valorUnitario * quantidade;
    }

    public int calcularTempoSeparacao() {
        return produto.getTempoSeparacao() * quantidade;
    }

    public Produto getProduto() {
        return produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }
        this.quantidade = quantidade;
    }
}
