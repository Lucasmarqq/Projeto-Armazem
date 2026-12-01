package br.cesupa.armazem.model;

import java.time.LocalDate;

public class Bebida extends ProdutoPerecivel implements Fragil {

    private int volumeMl;
    private boolean alcoolica;

    public Bebida() {
        super();
    }

    public Bebida(String nome, String descricao, double precoUnitario, double peso,
                  int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao,
                  LocalDate dataValidade, double temperaturaConservacao,
                  int volumeMl, boolean alcoolica) {
        super(nome, descricao, precoUnitario, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao,
                dataValidade, temperaturaConservacao);
        setVolumeMl(volumeMl);
        setAlcoolica(alcoolica);
    }

    @Override
    public double calcularTaxaManuseio() {
        return getPrecoUnitario() * 0.03; // 3%
    }

    @Override
    public String exibirDetalhes() {
        return super.exibirDetalhes()
                + "\nVolume: " + volumeMl + " ml"
                + "\nAlcoólica: " + (alcoolica ? "Sim" : "Não");
    }

    @Override
    public String getTipo() {
        return "Bebida";
    }

    @Override
    public double getTaxaEmbalagemEspecial() {
        return TAXA_EMBALAGEM;
    }

    @Override
    public String getInstrucoesManuseio() {
        return "Manter na vertical, pode vazar ou quebrar.";
    }

    public int getVolumeMl() {
        return volumeMl;
    }

    public void setVolumeMl(int volumeMl) {
        if (volumeMl <= 0) {
            throw new IllegalArgumentException("O volume deve ser maior que zero.");
        }
        this.volumeMl = volumeMl;
    }

    public boolean isAlcoolica() {
        return alcoolica;
    }

    public void setAlcoolica(boolean alcoolica) {
        this.alcoolica = alcoolica;
    }
}
