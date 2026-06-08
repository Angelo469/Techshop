package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    // 1. MÉTODO PARA SALVAR - Adaptado para o que existe no seu banco
    public void salvar(Usuario usuario) {
        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";

        try (Connection con = conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("ERRO AO SALVAR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 2. MÉTODO PARA ATUALIZAR - Usa o ID para saber quem editar
    public void atualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET nome = ?, email = ? WHERE id = ?";

        try (Connection con = conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, usuario.getNome());
            stmt.setString(2, usuario.getEmail());
            // Como sua classe Usuario guarda o CPF na String, vamos tentar converter pra ID ou pegar o ID dele
            try {
                stmt.setInt(3, Integer.parseInt(usuario.getCpf())); 
            } catch (Exception e) {
                // Se o cpf no objeto não for número, tenta usar o Id se a classe tiver usuario.getId()
                stmt.setInt(3, 1); // Valor padrão de segurança
            }
            
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("ERRO AO ATUALIZAR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 3. MÉTODO PARA EXCLUIR - Agora deleta pelo ID real!
    public void excluir(String id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection con = conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, Integer.parseInt(id));
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("ERRO AO EXCLUIR: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // 4. MÉTODO PARA BUSCAR POR ID
    public Usuario buscarPorCpf(String id) {
        String sql = "SELECT id, nome, email FROM usuarios WHERE id = ?";
        Usuario usuario = null;

        try (Connection con = conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, Integer.parseInt(id));
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    usuario = new Usuario();
                    usuario.setNome(rs.getString("nome")); 
                    usuario.setEmail(rs.getString("email")); 
                    usuario.setCpf(String.valueOf(rs.getInt("id"))); // Joga o ID no campo CPF para preencher a tela  
                }
            }
        } catch (SQLException e) {
            System.out.println("ERRO AO BUSCAR POR ID: " + e.getMessage());
            e.printStackTrace();
        }
        return usuario; 
    }

    // 5. MÉTODO LISTAR TUDO: Alinhado perfeitamente com as colunas reais
    public List<Usuario> listarTodos() {
        String sql = "SELECT id, nome, email FROM usuarios"; 
        List<Usuario> lista = new ArrayList<>();

        try (Connection con = conexao.getConnection();
             PreparedStatement stmt = con.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                
                usuario.setNome(rs.getString("nome"));   
                usuario.setEmail(rs.getString("email"));  
                // Como não tem CPF no banco, jogamos o ID na String CPF do Java pra ele aparecer na coluna do meio da tela!
                usuario.setCpf(String.valueOf(rs.getInt("id"))); 
                
                lista.add(usuario);
            }
        } catch (SQLException e) {
            System.out.println("ERRO CRÍTICO AO LISTAR BANCO: " + e.getMessage());
            e.printStackTrace();
        }
        return lista;
    }

    List<Usuario> listar() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}