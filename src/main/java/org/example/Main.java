package org.example;

public class Main {
    public int id;
    public String data;
    public Cliente cliente;
    public double total;

    public void cadastrar() {
        System.out.println("Iniciando nova venda...");
    }

    public void salvar() {
        System.out.println("Venda finalizada com sucesso!");
    }

    public static void main(String[] args) {
        System.out.println("=== SISTEMA TECHSTOCK - PROTÓTIPO ETAPA 1 ===");
        System.out.println("Desenvolvedor: Angelo");
        System.out.println("---------------------------------------------");

        
        Cliente cli = new Cliente();
        cli.nome = "Angelo";
        cli.cpf = "123.456.789-00";
        cli.email = "angelo@email.com";

      
        Produto prod = new Produto();
        prod.nome = "RTX 3050 6GB";
        prod.preco = 1450.00;
        prod.quantidadeEstoque = 5;

      
        Main v = new Main(); 
        v.cliente = cli;
        v.data = "10/05/2026";
        v.total = prod.preco;


        v.cadastrar();
        cli.salvar();
        prod.salvar();
        v.salvar();

        System.out.println("---------------------------------------------");
        System.out.println("Relatório: Venda de " + prod.nome + " para " + cli.nome);
        System.out.println("[STATUS]: Build finalizada com sucesso!");
  try {
    for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
        if ("Windows".equals(info.getName())) {
            javax.swing.UIManager.setLookAndFeel(info.getClassName());
            break;
        }
    }
} catch (Exception ex) {
    ex.printStackTrace();
}
    }
}