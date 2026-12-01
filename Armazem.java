package br.cesupa.armazem.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Armazem implements GerenciavelEstoque, Serializable {

    private String nome;
    private Endereco endereco;          // composição
    private double capacidadeMaxima;    // em kg
    private ArrayList<Produto> produtos = new ArrayList<>(); // agregação
    private int proximoCodigo = 1;

    public Armazem() {
        endereco = new Endereco();
    }

    public Armazem(String nome, String rua, int numero, String cidade, double capacidadeMaxima) {
        setNome(nome);
        endereco = new Endereco(rua, numero, cidade);
        setCapacidadeMaxima(capacidadeMaxima);
    }

    // ---------- GerenciavelEstoque ----------

    @Override
    public void adicionarProduto(Produto produto) {
        verificarCapacidade(produto.getPesoTotal()); // RN03
        produto.setCodigo(proximoCodigo);              // RN02
        proximoCodigo++;
        produtos.add(produto);
    }

    @Override
    public void atualizarProduto(int codigo, Produto novosDados) {
        Produto antigo = buscarProduto(codigo);
        // o peso do produto antigo sai do armazém antes de conferir o novo
        double pesoExtra = novosDados.getPesoTotal() - antigo.getPesoTotal();
        verificarCapacidade(pesoExtra);
        novosDados.setCodigo(codigo);
        produtos.set(produtos.indexOf(antigo), novosDados);
    }

    @Override
    public void removerProduto(int codigo) {
        produtos.remove(buscarProduto(codigo));
    }

    @Override
    public Produto buscarProduto(int codigo) {
        for (Produto p : produtos) {
            if (p.getCodigo() == codigo) {
                return p;
            }
        }
        throw new IllegalArgumentException("Produto não encontrado.");
    }

    @Override
    public List<Produto> listarProdutos() {
        return produtos;
    }

    // ---------- Reabastecimento ----------

    public void reabastecerProduto(Produto produto, int quantidade) {
        verificarCapacidade(produto.getPeso() * quantidade);
        produto.reabastecer(quantidade);
    }

    public void reabastecerProduto(ProdutoPerecivel produto, int quantidade, LocalDate novaValidade) {
        verificarCapacidade(produto.getPeso() * quantidade);
        produto.reabastecer(quantidade, novaValidade);
    }

    // ---------- Capacidade (RN03) ----------

    public double getPesoOcupado() {
        double total = 0;
        for (Produto p : produtos) {
            total += p.getPesoTotal();
        }
        return total;
    }

    public double getEspacoDisponivel() {
        return capacidadeMaxima - getPesoOcupado();
    }

    private void verificarCapacidade(double pesoNovo) {
        if (pesoNovo > getEspacoDisponivel()) {
            throw new IllegalArgumentException(String.format(
                    "Capacidade do armazém excedida! Espaço disponível: %.2f kg.", getEspacoDisponivel()));
        }
    }

    // ---------- Listas para as telas ----------

    // Produtos que o cliente pode ver: não vencidos e com estoque (RN04)
    public List<Produto> listarProdutosDisponiveis() {
        List<Produto> lista = new ArrayList<>();
        for (Produto p : produtos) {
            if (!p.isVencido() && p.getQuantidadeEstoque() > 0) {
                lista.add(p);
            }
        }
        return lista;
    }

    // ---------- Getters e setters ----------

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().length() < 3) {
            throw new IllegalArgumentException("O nome do armazém deve ter no mínimo 3 caracteres.");
        }
        this.nome = nome.trim();
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public double getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(double capacidadeMaxima) {
        if (capacidadeMaxima <= 0) {
            throw new IllegalArgumentException("A capacidade deve ser maior que zero.");
        }
        if (capacidadeMaxima < getPesoOcupado()) {
            throw new IllegalArgumentException("A capacidade não pode ser menor que o peso já ocupado.");
        }
        this.capacidadeMaxima = capacidadeMaxima;
    }

    @Override
    public String toString() {
        return nome + " (" + endereco.getCidade() + ")";
    }
}
