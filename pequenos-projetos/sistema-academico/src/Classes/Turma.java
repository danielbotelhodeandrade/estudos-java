package Classes;

import Interfaces.Cadastravel;

import java.util.Scanner;

public class Turma implements Cadastravel {

    private char letra;
    private int capacidadeMaxima = 0;
    private int quantidadeAlunos = 0;
    private static int turmasCadastradas = 0;
    Professor professor;
    Aluno[] alunos;
    Scanner scanner = new Scanner(System.in);

    public Turma() {}

    public Turma(char letra, int capacidadeMaxima) {
        this.letra = letra;
        this.capacidadeMaxima = capacidadeMaxima;
        this.alunos = new Aluno[capacidadeMaxima];
        this.quantidadeAlunos = 0;
        turmasCadastradas++;
    }

    @Override
    public void cadastrar() {
        System.out.println("\n====== CADASTRO DE TURMA ======\n");

        System.out.println("Letra atribuida: ");
        this.letra = scanner.nextLine().charAt(0);

        System.out.println("\nCapacidade máxima de alunos: ");
        this.capacidadeMaxima = scanner.nextInt();

        this.alunos = new Aluno[capacidadeMaxima];
        turmasCadastradas++;

        System.out.println("\nTurma cadastrada com sucesso!\n");
    }

    public void addAluno(Aluno aluno) {
        this.alunos[quantidadeAlunos] = aluno;
        quantidadeAlunos++;
    }

    public void mostrarResumo() {
        System.out.println("\n==================================");
        System.out.println("RESUMO DA TURMA " + letra);
        System.out.println("==================================\n");

        for (int i = 0; i < quantidadeAlunos; i++) {
            System.out.println((i + 1) + " - " + alunos[i].getNome());
            System.out.println("    Média: " + alunos[i].getMedia());
            System.out.println("    Situação: " + alunos[i].getSituacao());
            System.out.println();
        }

        System.out.println("==================================\n");
    }

    public char getLetra() {
        return letra;
    }

    public void setLetra(char letra) {
        this.letra = letra;
    }

    public Aluno[] getAlunos() {
        return alunos;
    }

    public void setAlunos(Aluno[] alunos) {
        this.alunos = alunos;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public int getQuantidadeAlunos() {
        return quantidadeAlunos;
    }

    public void setQuantidadeAlunos(int quantidadeAlunos) {
        this.quantidadeAlunos = quantidadeAlunos;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public void setCapacidadeMaxima(int capacidadeMaxima) {
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public static int getTurmasCadastradas() {
        return turmasCadastradas;
    }

    public static void setTurmasCadastradas(int turmasCadastradas) {
        Turma.turmasCadastradas = turmasCadastradas;
    }
}