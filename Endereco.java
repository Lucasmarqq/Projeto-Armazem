package br.cesupa.armazem.model;

import java.io.Serializable;

// Composição: o Endereco é criado pelo próprio Armazem
public class Endereco implements Serializable {

    private String rua;
    private int numero;
    private String cidade;

    public Endereco() {
    }

    public Endereco(String rua, int numero, String cidade) {
        setRua(rua);
        setNumero(numero);
        setCidade(cidade);
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        if (rua == null || rua.trim().length() < 3) {
            throw new IllegalArgumentException("A rua deve ter no mínimo 3 caracteres.");
        }
        this.rua = rua.trim();
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número do endereço deve ser maior que zero.");
        }
        this.numero = numero;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        if (cidade == null || cidade.trim().length() < 3) {
            throw new IllegalArgumentException("A cidade deve ter no mínimo 3 caracteres.");
        }
        this.cidade = cidade.trim();
    }

    @Override
    public String toString() {
        return rua + ", " + numero + " - " + cidade;
    }
}
