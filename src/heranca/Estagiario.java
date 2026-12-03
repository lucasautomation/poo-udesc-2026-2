package heranca;

public class Estagiario extends Funcionario {
    private double bolsaAuxilio;

    public Estagiario(String nome, String cpf, double salarioBase, double bolsaAuxilio) {
        super(nome, cpf, 0.0);
        this.bolsaAuxilio = bolsaAuxilio;
    }
    @Override
    public String toString(){
        return super.toString() + " Mas sou estagiário e meu salário é uma bolsa auxílio!";
    }

    @Override
    public double calcularSalario(){
        return this.bolsaAuxilio;
    }

}
