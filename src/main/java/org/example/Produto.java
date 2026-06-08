package org.example;

public class Produto {
    public String nome;
    public double preco;
    public int quantidadeEstoque;

    public void salvar() {
        System.out.println("Produto " + nome + " salvo no estoque com sucesso!");
    }
}