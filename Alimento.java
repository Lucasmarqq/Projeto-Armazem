package br.cesupa.armazem.model;

import java.time.LocalDate;

public class Alimento extends ProdutoPerecivel {

    private String categoria;
    private boolean organico;

    public Alimento() {
        super();
    }

    public Alimento(String nome, String descricao, double precoUnitario, double peso,
                    int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao,
                    LocalDate dataValidade, double temperaturaConservacao,
                    String categoria, boolean organico) {
        super(nome, descricao, precoUnitario, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao,
                dataValidade, temperaturaConservacao);
        setCategoria(categoria);
        setOrganico(organico);
    }

    @Override
    public double calcularTaxaManuseio() {
        return getPrecoUnitario() * 0.02; // 2%
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes()
                + "\nCategoria: " + categoria
                + "\nOrgânico: " + (organico ? "Sim" : "Não");
    }

    @Override
    public String getTipo() {
        return "Alimento";
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Informe a categoria do alimento.");
        }
        this.categoria = categoria.trim();
    }

    public boolean isOrganico() {
        return organico;
    }

    public void setOrganico(boolean organico) {
        this.organico = organico;
    }
}
