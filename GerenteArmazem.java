package br.cesupa.armazem.model;

// Agregação: o gerente apenas referencia o armazém que gerencia
public class GerenteArmazem extends Usuario {

    private Armazem armazem;

    public GerenteArmazem() {
        super();
    }

    public GerenteArmazem(String nome, String email, String senha) {
        super(nome, email, senha);
    }

    @Override
    public String getPerfil() {
        return "Gerente do Armazém";
    }

    public Armazem getArmazem() {
        return armazem;
    }

    public void setArmazem(Armazem armazem) {
        this.armazem = armazem;
    }
}
