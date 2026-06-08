package org.example;

import java.util.List;

public class Principal {
    public static void main(String[] args) {
        
        UsuarioDAO dao = new UsuarioDAO();

        
        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome("Fulano de Ciclano");
        novoUsuario.setEmail("fulano@email.com");

        System.out.println("--- Testando o Salvar ---");
        dao.salvar(novoUsuario);

        
        System.out.println("\n--- Testando o Listar ---");
        List<Usuario> lista = dao.listar();
        
        for (Usuario u : lista) {
            System.out.println("ID: " + u.getId() + " | Nome: " + u.getNome() + " | Email: " + u.getEmail());
        }
    }
}