package main21;

import java.util.Scanner;


public class Main21 {

    
    public static void main(String[] args) {
        // TODO code application logic here
       Scanner sc = new Scanner(System.in);

        // Entrada do nome
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();

        // Entrada da idade
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        // Criando objeto Usuario com os dados digitados
        Usuario usuario = new Usuario(nome, idade);

        // Verificando idade
        if (usuario.getIdade() >= 18) {
            System.out.println("Olá " + usuario.getNome() + ", você pode entrar! É maior de idade.");
        } else {
            System.out.println("Infelizmente " + usuario.getNome() + ", você não pode entrar. É de menor!");
        }

        sc.close();    }
}
    
