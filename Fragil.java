package br.cesupa.armazem.model;

// Interface para produtos que precisam de embalagem especial (Eletronico e Bebida)
public interface Fragil {

    double TAXA_EMBALAGEM = 4.00; // R$ 4,00 por unidade (RN06)

    double getTaxaEmbalagemEspecial();

    String getInstrucoesManuseio();
}
