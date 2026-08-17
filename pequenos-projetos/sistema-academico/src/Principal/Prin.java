package Principal;

import Classes.Aluno;
import Classes.Menu;
import Classes.Professor;
import Classes.Turma;

import java.util.Scanner;

public class Prin {

    public static void main(String[] args) {

        final int MAX_ALUNOS = 300;
        final int MAX_PROFESSORES = 10;
        final int MAX_TURMAS = 300;
        int sair = 0;

        Aluno[] aluno = new Aluno[MAX_ALUNOS];
        Professor[] professor = new Professor[MAX_PROFESSORES];
        Turma[] turma = new Turma[MAX_TURMAS];
        Menu menu = new Menu();
        Scanner scanner = new Scanner(System.in);

        inicializar(turma, professor, aluno);

        int escolha = 0;
        int indiceProfessor = 3, indiceAluno = 10, indiceTurma = 3;

        while (sair == 0) {
            switch (menu.principal()) {
                case 1:
                    professor[indiceProfessor] = new Professor();
                    professor[indiceProfessor].cadastrar();
                    indiceProfessor++;
                    break;
                case 2:
                    aluno[indiceAluno] = new Aluno();
                    aluno[indiceAluno].cadastrar();
                    indiceAluno++;
                    break;
                case 3:
                    turma[indiceTurma] = new Turma();
                    turma[indiceTurma].cadastrar();
                    indiceTurma++;
                    break;
                case 4: {
                    int i = menu.alunosTotais(MAX_ALUNOS, aluno);
                    int j = menu.turmas(MAX_TURMAS, turma);
                    aluno[i].setTurma(turma[j]);
                    turma[j].addAluno(aluno[i]);
                    break;
                }
                case 5: {
                    int j = menu.turmas(MAX_TURMAS, turma);
                    int i = menu.alunosDaTurma(turma[j]);
                    switch (menu.notas(turma[j].getAlunos()[i])) {
                        case 1:
                            turma[j].getAlunos()[i].setNota1();
                            break;
                        case 2:
                            turma[j].getAlunos()[i].setNota2();
                            break;
                        case 3:
                            turma[j].getAlunos()[i].setNota1();
                            turma[j].getAlunos()[i].setNota2();
                            break;
                        case 4:
                            break;
                    }
                    break;
                }
                case 6:
                    System.out.println("\n==================================");
                    System.out.println("LISTAGEM DE ALUNOS");
                    System.out.println("==================================");

                    for (int j = 0; j < Turma.getTurmasCadastradas(); j++) {
                        System.out.println("\nTurma " + turma[j].getLetra() + ":");
                        System.out.println("----------------------------------");

                        for (int i = 0; i < turma[j].getQuantidadeAlunos(); i++) {
                            System.out.println((i + 1) + " - " + turma[j].getAlunos()[i].getNome());
                            System.out.println("    CPF: " + turma[j].getAlunos()[i].getCpf());
                            System.out.println("    Matrícula: " + turma[j].getAlunos()[i].getMatricula());
                            System.out.println("    Idade: " + turma[j].getAlunos()[i].getIdade());

                            if (turma[j].getAlunos()[i].getNota1() >= 0)
                                System.out.println("    Nota 1: " + turma[j].getAlunos()[i].getNota1());
                            else
                                System.out.println("    Nota 1: não lançada");

                            if (turma[j].getAlunos()[i].getNota2() >= 0)
                                System.out.println("    Nota 2: " + turma[j].getAlunos()[i].getNota2());
                            else
                                System.out.println("    Nota 2: não lançada");

                            System.out.println();
                        }
                    }

                    System.out.println("==================================\n");
                    break;
                case 7:
                    turma[menu.turmas(MAX_TURMAS, turma)].mostrarResumo();
                    break;
                case 0:
                    System.out.println("Tchau!");
                    sair = 1;
                    break;
                default:
                    System.out.println("Escolha inválida!");
                    break;
            }
        }
    }

    public static void inicializar(Turma[] turma, Professor[] professor, Aluno[] aluno) {
        turma[0] = new Turma('A', 30);
        turma[1] = new Turma('B', 40);
        turma[2] = new Turma('C', 35);

        professor[0] = new Professor("Claudinei", 44, "48790125437", turma[0], "Física", 7800.00);
        professor[1] = new Professor("Marcos Augusto", 53, "60937680345", turma[1], "Matemática", 7800.00);
        professor[2] = new Professor("Ana Beatriz", 44, "99970644311", turma[2], "Química", 1000.00);

        aluno[0] = new Aluno("Daniel Andrade", 14, "77743210988", 9.5, 8.7, turma[0]);
        aluno[1] = new Aluno("Mariana Costa", 15, "12345678901", 7.5, 8.0, turma[0]);
        aluno[2] = new Aluno("Lucas Ferreira", 14, "23456789012", 6.0, 7.2, turma[0]);

        aluno[3] = new Aluno("Camila Ribeiro", 15, "78901234567", 8.2, 7.9, turma[1]);
        aluno[4] = new Aluno("Pedro Henrique", 14, "89012345678", 6.8, 7.1, turma[1]);

        aluno[5] = new Aluno("Felipe Rocha", 14, "22334455667", 8.0, 8.5, turma[2]);
        aluno[6] = new Aluno("Laura Mendes", 15, "33445566778", 9.1, 9.4, turma[2]);
        aluno[7] = new Aluno("Matheus Barros", 14, "44556677889", 6.4, 7.0, turma[2]);
        aluno[8] = new Aluno("Helena Cardoso", 15, "55667788990", 7.8, 8.2, turma[2]);
        aluno[9] = new Aluno("Vinícius Teixeira", 14, "66778899001", 5.9, 6.7, turma[2]);

        for (int i = 0; i <= 2; i++) {
            turma[0].addAluno(aluno[i]);
        }

        for (int i = 3; i <= 4; i++) {
            turma[1].addAluno(aluno[i]);
        }

        for (int i = 5; i <= 9; i++) {
            turma[2].addAluno(aluno[i]);
        }
    }
}
