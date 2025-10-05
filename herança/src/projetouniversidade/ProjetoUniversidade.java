package projetouniversidade;

public class ProjetoUniversidade {
    public static void main(String args[]){

        Aluno aluno1 = new Aluno();
        aluno1.nome = "Eduardo"; //(Funciona, pois é um atributo da classe Aluno)
        aluno1.idade = 26; //(Funciona, grças a herança)
        aluno1.sexo = "M";
        aluno1.cancelarMatr();

        Professor prof1 = new Professor();
        prof1.nome = "Max"; //(Funciona, pois é um atributo da classe professor)
        prof1.idade = 49; //(Funciona, grças a herança)
        prof1.sexo = "M";
        prof1.receberAum(2000);
        //prof1.cpf = "097.098.889-13"; //(NÂO funciona, pois cpf é privado em pessoa)

        Funcionario funci1 = new Funcionario();
        funci1.nome = "Maria";
        funci1.idade = 56;
        funci1.sexo = "F";
        funci1.mudarTrabalho("Recepção");
        
        prof1.fazerAniv();


    }
}
