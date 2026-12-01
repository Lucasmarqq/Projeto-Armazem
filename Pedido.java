package br.cesupa.armazem.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Pedido implements Serializable {

    private Cliente cliente;   // agregação
    private Armazem armazem;   // agregação
    private ArrayList<ItemPedido> itens = new ArrayList<>(); // composição
    private String status = "ABERTO";

    public Pedido() {
    }

    public Pedido(Cliente cliente, Armazem armazem) {
        this.cliente = cliente;
        this.armazem = armazem;
    }

    // RN07: se o produto já está no pedido, soma a quantidade
    public void adicionarItem(Produto produto, int quantidade) {
        if (status.equals("FINALIZADO")) {
            throw new IllegalStateException("O pedido já foi finalizado.");
        }
        ItemPedido existente = null;
        for (ItemPedido item : itens) {
            if (item.getProduto() == produto) {
                existente = item;
            }
        }
        int total = quantidade;
        if (existente != null) {
            total += existente.getQuantidade();
        }
        if (quantidade <= 0 || total > produto.getQuantidadeEstoque()) {
            throw new IllegalArgumentException("Quantidade inválida. Estoque disponível de "
                    + produto.getNome() + ": " + produto.getQuantidadeEstoque());
        }
        if (existente != null) {
            existente.setQuantidade(total);
        } else {
            itens.add(new ItemPedido(produto, quantidade)); // o pedido cria seus itens
        }
    }

    public void removerItem(ItemPedido item) {
        itens.remove(item);
    }

    // RN08
    public double calcularTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.calcularValor();
        }
        return total;
    }

    public int calcularTempoEspera() {
        int minutos = 0;
        for (ItemPedido item : itens) {
            minutos += item.calcularTempoSeparacao();
        }
        return minutos;
    }

    // Usa somente a interface Fragil, sem depender de Bebida ou Eletronico
    public List<String> listarInstrucoesManuseio() {
        List<String> instrucoes = new ArrayList<>();
        for (ItemPedido item : itens) {
            if (item.getProduto() instanceof Fragil fragil) {
                instrucoes.add(item.getProduto().getNome() + ": " + fragil.getInstrucoesManuseio());
            }
        }
        return instrucoes;
    }

    // RN09
    public void finalizar() {
        if (itens.isEmpty()) {
            throw new IllegalStateException("O pedido precisa ter pelo menos um item.");
        }
        // primeiro confere todos os itens, depois baixa o estoque
        for (ItemPedido item : itens) {
            if (item.getQuantidade() > item.getProduto().getQuantidadeEstoque()) {
                throw new IllegalStateException("Estoque insuficiente para o item: "
                        + item.getProduto().getNome());
            }
        }
        for (ItemPedido item : itens) {
            item.getProduto().baixarEstoque(item.getQuantidade());
        }
        status = "FINALIZADO";
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Armazem getArmazem() {
        return armazem;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public String getStatus() {
        return status;
    }
}
