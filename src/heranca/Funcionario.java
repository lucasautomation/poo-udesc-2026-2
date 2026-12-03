package heranca;

public abstract class Funcionario {
    private String nome;
    private String cpf;
    private double salarioBase;

    public Funcionario(String nome, String cpf, double salarioBase) {
        this.nome = nome;
        this.cpf = cpf;
        this.salarioBase = salarioBase;
    }

    public double calcularSalario(){
        return this.salarioBase;
    }
    @Override
    public String toString(){
        return "Funcionário: " + nome + "CPF: " + cpf + "salario base R$ " + this.calcularSalario();
    }
}
