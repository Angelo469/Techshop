package org.example;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexao {
   private static final String URL = "jdbc:mysql://localhost:3306/projeto_integrador";
   private static final String USUARIO = "root"; 
   private static final String SENHA = "Angolo10"; 

   public static Connection getConnection() {
   try {
       return DriverManager.getConnection(URL, USUARIO, SENHA);
   } catch (SQLException e) {
    
        e.printStackTrace(); 
        throw new RuntimeException("Erro ao conectar", e);
    }
}
    }
