package Classes;

import java.util.Scanner;

public class Menu {

    Scanner scanner = new Scanner(System.in);

    public int principal() {
        System.out.println("\n==================================");
        System.out.println("MENU PRINCIPAL");
        System.out.println("==================================");
        System.out.println("1 - Cadastrar professor");
        System.out.println("2 - Cadastrar aluno");
        System.out.println("3 - Cadastrar turma");
        System.out.println("4 - Matricular aluno na turma");
        System.out.println("5 - Lançar notas");
        System.out.println("6 - Listar alunos");
        System.out.println("7 - Exibir resumo da turma");
        System.out.println("0 - Sair");
        System.out.println("==================================");
        System.out.println("Escolha uma opção: ");

        return scanner.nextInt();
    }

    public int alunosTotais(int max_alunos, Aluno[] aluno) {
        System.out.println("\n==================================");
        System.out.println("SELECIONE O ALUNO");
        System.out.println("==================================");

        for (int i = 0; i < max_alunos; i++) {
            if (aluno[i] != null)
                System.out.println((i + 1) + " - " + aluno[i].getNome());
        }

        System.out.println("==================================");
        System.out.println("Opção: ");

        return (scanner.nextInt() - 1);
    }

    public int alunosDaTurma(Turma turma) {
        System.out.println("\n==================================");
        System.out.println("ALUNOS DA TURMA " + turma.getLetra());
        System.out.println("==================================");

        for (int i = 0; i < turma.getQuantidadeAlunos(); i++) {
            System.out.println((i + 1) + " - " + turma.alunos[i].getNome());
        }

        System.out.println("==================================");
        System.out.println("Opção: ");

        return (scanner.nextInt() - 1);
    }

    public int turmas(int max_turmas, Turma[] turma) {
        System.out.println("\n==================================");
        System.out.println("SELECIONE UMA TURMA");
        System.out.println("==================================");

        for (int i = 0; i < max_turmas; i++) {
            if (turma[i] != null)
                System.out.println((i + 1) + " - Turma " + turma[i].getLetra());
        }

        System.out.println("==================================");
        System.out.println("Opção: ");

        return (scanner.nextInt() - 1);
    }

    public int notas(Aluno aluno) {
        System.out.println("\n==================================");
        System.out.println("LANÇAMENTO DE NOTAS");
        System.out.println("==================================");
        System.out.println("Aluno: " + aluno.getNome());
        System.out.println("----------------------------------");
        System.out.println("1 - Nota 1");
        System.out.println("2 - Nota 2");
        System.out.println("3 - Nota 1 e 2");
        System.out.println("4 - Voltar");
        System.out.println("==================================");
        System.out.println("Opção: ");

        return scanner.nextInt();
    }
}