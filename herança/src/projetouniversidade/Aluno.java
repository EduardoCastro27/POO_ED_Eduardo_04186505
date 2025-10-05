package projetouniversidade;

public class Aluno extends Pessoa {
    int matricula;
    String curso;
    
    void cancelarMatr() {
        System.out.println("Matricula de " + nome + " cancelada.!");
    }
}
