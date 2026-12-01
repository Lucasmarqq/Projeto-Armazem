package br.cesupa.armazem.model;

import java.util.List;

// Contrato de gerenciamento dos produtos (implementado por Armazem)
public interface GerenciavelEstoque {

    void adicionarProduto(Produto produto);

    void atualizarProduto(int codigo, Produto novosDados);

    void removerProduto(int codigo);

    Produto buscarProduto(int codigo);

    List<Produto> listarProdutos();
}
