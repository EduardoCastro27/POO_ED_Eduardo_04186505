package projetouniversidade;

public class Professor extends Pessoa {
    protected String especialidade;
    protected double salario;
    
    void receberAum(double aumento) {
        this.salario += aumento;
        System.out.println("Prfessor " + nome + " recebeu um aumento. Seu novo salário é de: R% " + salario);
    }
}
