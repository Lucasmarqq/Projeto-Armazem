package br.cesupa.armazem.model;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;

// Guarda as listas do sistema e salva tudo em arquivo (RN10)
public class Sistema implements Persistivel {

    private static final String ARQUIVO = "dados.dat";

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Armazem> armazens = new ArrayList<>();
    private ArrayList<Pedido> pedidos = new ArrayList<>();

    public void cadastrarUsuario(Usuario usuario) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(usuario.getEmail())) {
                throw new IllegalArgumentException("Já existe um usuário com esse e-mail.");
            }
        }
        usuarios.add(usuario);
        salvar();
    }

    public Usuario login(String email, String senha) {
        for (Usuario u : usuarios) {
            if (u.getEmail().equalsIgnoreCase(email) && u.verificarSenha(senha)) {
                return u;
            }
        }
        throw new IllegalArgumentException("E-mail ou senha inválidos.");
    }

    public void cadastrarArmazem(GerenteArmazem gerente, Armazem armazem) {
        armazens.add(armazem);
        gerente.setArmazem(armazem);
    }

    public void finalizarPedido(Pedido pedido) {
        pedido.finalizar();
        pedidos.add(pedido);
        salvar();
    }

    public ArrayList<Armazem> getArmazens() {
        return armazens;
    }

    @Override
    public void salvar() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(ARQUIVO))) {
            out.writeObject(usuarios);
            out.writeObject(armazens);
            out.writeObject(pedidos);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao salvar os dados: " + e.getMessage());
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public void carregar() {
        if (!new File(ARQUIVO).exists()) {
            criarDadosIniciais();
            return;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(ARQUIVO))) {
            usuarios = (ArrayList<Usuario>) in.readObject();
            armazens = (ArrayList<Armazem>) in.readObject();
            pedidos = (ArrayList<Pedido>) in.readObject();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao carregar os dados: " + e.getMessage());
        }
    }

    // Dados de exemplo para a primeira execução
    private void criarDadosIniciais() {
        GerenteArmazem gerente = new GerenteArmazem("Gerente", "gerente@armazem.com", "123456");
        Cliente cliente = new Cliente("Cliente", "cliente@armazem.com", "123456");
        Armazem armazem = new Armazem("Armazém Central", "Av. Almirante Barroso", 1500, "Belém", 5000);

        LocalDate hoje = LocalDate.now();
        armazem.adicionarProduto(new Alimento("Arroz 5 kg", "Tipo 1", 25.00, 5, 100, 20, 2,
                hoje.plusMonths(8), 25, "Grãos", false));
        armazem.adicionarProduto(new Alimento("Leite 1 L", "Integral", 5.50, 1, 10, 15, 1,
                hoje.plusMonths(3), 8, "Laticínios", false));
        armazem.adicionarProduto(new Bebida("Suco de cupuaçu", "Garrafa", 9.90, 1.2, 40, 10, 1,
                hoje.plusMonths(2), 5, 1000, false));
        armazem.adicionarProduto(new Eletronico("Monitor 24 pol.", "Full HD", 800.00, 4.5, 15, 5, 5,
                220, 12));

        usuarios.add(gerente);
        usuarios.add(cliente);
        cadastrarArmazem(gerente, armazem);
        salvar();
    }
}
