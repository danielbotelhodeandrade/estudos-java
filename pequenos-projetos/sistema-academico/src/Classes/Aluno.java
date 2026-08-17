package Classes;

import Enumeracoes.SituacaoAluno;
import Interfaces.Cadastravel;

import java.util.Scanner;

public class Aluno extends Pessoa {

    private String matricula;
    private double nota1 = -1;
    private double nota2 = -1;
    private double media = -1;
    SituacaoAluno situacao;
    Turma turma;
    private static int contadorMatriculas = 0;

    public Aluno() {}

    public Aluno(String nome, int idade, String cpf, double nota1, double nota2, Turma turma) {
        this.setNome(nome);
        this.setIdade(idade);
        this.setCpf(cpf);
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.turma = turma;
        this.matricula = "260026" + String.valueOf(contadorMatriculas);
        contadorMatriculas++;
        calcularMedia();
    }


    @Override
    public void cadastrar() {
        System.out.println("\n====== CADASTRO DE ALUNO ======\n");

        super.cadastrar();

        this.matricula = "260026" + String.valueOf(contadorMatriculas);
        contadorMatriculas ++;
        calcularMedia();

        System.out.println("\nAluno cadastrado com sucesso!\n");
    }

    @Override
    public void exibirPerfil() {
        System.out.println("\n==================================");
        System.out.println("PERFIL DO ALUNO");
        System.out.println("==================================");
        System.out.println("Nome: " + this.getNome());
        System.out.println("Idade: " + this.getIdade());
        System.out.println("CPF: " + this.getCpf());
        System.out.println("Matrícula: " + this.matricula);
        System.out.println("==================================\n");
    }

    public void calcularMedia() {
        if (nota1 >= 0 && nota2 >= 0) {
            media = (nota1 + nota2) / 2;
            if (media >= 6) {
                situacao = SituacaoAluno.APROVADO;
            } else {
                situacao = SituacaoAluno.REPROVADO;
            }
        } else if (nota1 >= 0) {
            media = nota1 / 2;
            situacao = SituacaoAluno.EM_ANDAMENTO;
        } else if (nota2 >= 0) {
            media = nota2 / 2;
            situacao = SituacaoAluno.EM_ANDAMENTO;
        } else {
            media = -1;
            situacao = SituacaoAluno.EM_ANDAMENTO;
        }
    }


    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getNota1() {
        return nota1;
    }

    public void setNota1() {
        System.out.println("\nNota 1: ");
        this.nota1 = scanner.nextDouble();
        calcularMedia();
        System.out.println("\nNota 1 lançada com sucesso!\n");
    }

    public double getNota2() {
        return nota2;
    }

    public void setNota2() {
        System.out.println("\nNota 2: ");
        this.nota2 = scanner.nextDouble();
        calcularMedia();
        System.out.println("\nNota 2 lançada com sucesso!\n");
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public void setNota1(double nota1) {
        this.nota1 = nota1;
        calcularMedia();
    }

    public void setNota2(double nota2) {
        this.nota2 = nota2;
        calcularMedia();
    }

    public static int getContadorMatriculas() {
        return contadorMatriculas;
    }

    public static void setContadorMatriculas(int contadorMatriculas) {
        Aluno.contadorMatriculas = contadorMatriculas;
    }

    public SituacaoAluno getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoAluno situacao) {
        this.situacao = situacao;
    }

    public double getMedia() {
        return media;
    }

    public void setMedia(double media) {
        this.media = media;
    }
}