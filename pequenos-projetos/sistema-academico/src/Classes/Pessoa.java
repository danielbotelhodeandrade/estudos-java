package Classes;

import Interfaces.Cadastravel;

import java.util.Scanner;

public abstract class Pessoa implements Cadastravel {
    private String nome;
    private String cpf;
    private int idade;
    Scanner scanner = new Scanner(System.in);

    public abstract void exibirPerfil();

    @Override
    public void cadastrar() {
        System.out.println("Nome: ");
        this.setNome(scanner.nextLine());

        System.out.println("\nCPF: ");
        this.setCpf(scanner.nextLine());

        System.out.println("\nIdade: ");
        this.setIdade(scanner.nextInt());
        scanner.nextLine();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}