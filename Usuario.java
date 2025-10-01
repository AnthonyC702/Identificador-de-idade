package main21;

import java.util.Scanner; // Import Scanner para transferencia de dados para o Main
public class Usuario {

  
   private String nome; 
    private int idade;

    public Usuario(String nome, int idade) { // Método construtor para ida e retorno de dados
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
