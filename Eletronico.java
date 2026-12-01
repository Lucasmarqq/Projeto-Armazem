package br.cesupa.armazem.model;

public class Eletronico extends Produto implements Fragil {

    private int voltagem;
    private int garantiaMeses;

    public Eletronico() {
        super();
    }

    public Eletronico(String nome, String descricao, double precoUnitario, double peso,
                      int quantidadeEstoque, int estoqueMinimo, int tempoSeparacao,
                      int voltagem, int garantiaMeses) {
        super(nome, descricao, precoUnitario, peso, quantidadeEstoque, estoqueMinimo, tempoSeparacao);
        setVoltagem(voltagem);
        setGarantiaMeses(garantiaMeses);
    }

    @Override
    public double calcularTaxaManuseio() {
        return getPrecoUnitario() * 0.05; // 5%
    }

    @Override
    public String exibirDetalhes() {
        return detalhesGerais()
                + "\nVoltagem: " + voltagem + " V"
                + "\nGarantia: " + garantiaMeses + " meses";
    }

    @Override
    public String getTipo() {
        return "Eletrônico";
    }

    @Override
    public double getTaxaEmbalagemEspecial() {
        return TAXA_EMBALAGEM;
    }

    @Override
    public String getInstrucoesManuseio() {
        return "Evitar impactos e umidade.";
    }

    public int getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(int voltagem) {
        if (voltagem != 110 && voltagem != 220) {
            throw new IllegalArgumentException("A voltagem deve ser 110 ou 220.");
        }
        this.voltagem = voltagem;
    }

    public int getGarantiaMeses() {
        return garantiaMeses;
    }

    public void setGarantiaMeses(int garantiaMeses) {
        if (garantiaMeses < 0 || garantiaMeses > 60) {
            throw new IllegalArgumentException("A garantia deve estar entre 0 e 60 meses.");
        }
        this.garantiaMeses = garantiaMeses;
    }
}
