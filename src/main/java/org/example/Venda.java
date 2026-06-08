package org.example;

public class Venda {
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

        // Criando e configurando o Cliente
        Cliente cli = new Cliente();
        cli.nome = "Angelo";
        cli.cpf = "123.456.789-00";
        cli.email = "angelo@email.com";

        // Criando e configurando o Produto
        Produto prod = new Produto();
        prod.nome = "RTX 3050 6GB";
        prod.preco = 1450.00;
        prod.quantidadeEstoque = 5;

        // Criando a Venda e ligando ao Cliente
        Venda v = new Venda();
        v.cliente = cli;
        v.data = "10/05/2026";
        v.total = prod.preco;

        // Executando as ações do protótipo
        v.cadastrar();
        cli.salvar();
        prod.salvar();
        v.salvar();

        System.out.println("---------------------------------------------");
        System.out.println("Relatório: Venda de " + prod.nome + " para " + cli.nome);
        System.out.println("[STATUS]: Build finalizada com sucesso!");
    }
}