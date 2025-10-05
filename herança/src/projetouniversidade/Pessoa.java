package projetouniversidade;

public class Pessoa {
    protected String nome;
    protected int idade;
    protected String sexo;
    
    void fazerAniv(){
        this.idade++;
        System.out.println(nome + " ja fez aniversario. Ele tem agora: " + idade + " anos");
        //rotina para realizar cadastro...
    }

}