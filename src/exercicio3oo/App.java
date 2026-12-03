package exercicio3oo;

import java.text.NumberFormat;
import java.util.Locale;

class Funcionario {
    private String nome;
    private int numDependentes;

    public Funcionario(String nome, int numDependentes) {
        this.nome = nome;
        this.numDependentes = numDependentes;
    }
    public Funcionario() {
        this.nome = "";
        this.numDependentes = 0;
    }
    public String getNome() { return this.nome; }
    public int getNumDependentes() { return this.numDependentes; }
    public void setNome(String nome) { this.nome = nome; }
    public void setNumDependentes(int numDependentes) { this.numDependentes = numDependentes; }
    public void imprimirDados() {
        System.out.println("Dados do Funcionário");
        System.out.println("====================");
        System.out.println("Nome.........: " + this.nome);
        System.out.println("# dependentes: " + this.numDependentes);     }
    public double calcularAdicionalDependentes(double valorPorDependente) {
        return valorPorDependente * this.numDependentes;
    }

    @Override     public String toString() {
        return "Objeto da classe 'Funcionario': [Nome: " + this.nome + " - " +
                "Número de dependentes: " + this.numDependentes + "]";
    }
}

public class App {
    public static void main(String[] args) {
        Locale.setDefault(new Locale("pt", "BR"));
        Funcionario fulano = new Funcionario("Fulano da Silva", 5);
        fulano.setNumDependentes(10);
        System.out.println(fulano);
        fulano.imprimirDados();
        double total = fulano.calcularAdicionalDependentes(100);
        NumberFormat nf = NumberFormat.getCurrencyInstance();
        System.out.println("Valor total pago por todos os dependentes: " + nf.format(total));
    }
}
