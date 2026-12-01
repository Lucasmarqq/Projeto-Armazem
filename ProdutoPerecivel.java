package br.cesupa.armazem.model;

import java.time.LocalDate;

// Classe abstrata intermediária: Produto -> ProdutoPerecivel -> Alimento / Bebida
public abstract class ProdutoPerecivel extends Produto {

    private LocalDate dataValidade;
    private double temperaturaConservacao;

    public ProdutoPerecivel() {
        super();
    }

    public ProdutoPerecivel(String nome, String descricao, double precoUnitario, double peso,
                            int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao,
                            LocalDate dataValidade, double temperaturaConservacao) {
        super(nome, descricao, precoUnitario, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao);
        setDataValidade(dataValidade);
        setTemperaturaConservacao(temperaturaConservacao);
    }

    // Sobrecarga de reabastecer: o novo lote também tem nova validade
    public void reabastecer(int quantidade, LocalDate novaValidade) {
        setDataValidade(novaValidade);
        super.reabastecer(quantidade);
    }

    @Override
    public boolean isVencido() {
        return dataValidade.isBefore(LocalDate.now());
    }

    @Override
    public String exibirDetalhes() {
        return detalhesGerais()
                + "\nValidade: " + dataValidade
                + "\nTemperatura: " + temperaturaConservacao + " °C";
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        if (dataValidade == null || dataValidade.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("A data de validade não pode estar no passado.");
        }
        this.dataValidade = dataValidade;
    }

    public double getTemperaturaConservacao() {
        return temperaturaConservacao;
    }

    public void setTemperaturaConservacao(double temperaturaConservacao) {
        this.temperaturaConservacao = temperaturaConservacao;
    }
}
