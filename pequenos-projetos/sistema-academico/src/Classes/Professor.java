package Classes;

public class Professor extends Pessoa{
    private String especialidade;
    private double salario;
    Turma turma;

    public Professor() {}

    public Professor(String nome, int idade, String cpf, Turma turma, String especialidade, double salario) {
        this.setNome(nome);
        this.setIdade(idade);
        this.setCpf(cpf);
        this.turma = turma;
        this.especialidade = especialidade;
        this.salario = salario;
    }

    @Override
    public void cadastrar() {
        System.out.println("\n====== CADASTRO DE PROFESSOR ======\n");

        super.cadastrar();

        System.out.println("\nEspecialidade: ");
        this.especialidade = scanner.nextLine();

        System.out.println("\nSalário: ");
        this.salario = scanner.nextDouble();

        System.out.println("\nProfessor cadastrado com sucesso!\n");
    }

    @Override
    public void exibirPerfil() {
        System.out.println("\n==================================");
        System.out.println("PERFIL DO PROFESSOR");
        System.out.println("==================================");
        System.out.println("Nome: " + this.getNome());
        System.out.println("Idade: " + this.getIdade());
        System.out.println("CPF: " + this.getCpf());
        System.out.println("Especialidade: " + this.especialidade);
        System.out.println("Salário: R$" + this.salario);
        System.out.println("==================================\n");
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
}