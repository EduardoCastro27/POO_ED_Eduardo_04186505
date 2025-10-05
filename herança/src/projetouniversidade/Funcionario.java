package projetouniversidade;

public class Funcionario extends Pessoa {
    private String setor;
    boolean trabalhando;

    void mudarTrabalho(String novoSetor) {
        this.setor = novoSetor;
        System.out.println(nome + " mudou de setor, seu novo setor agora é a: " + setor);
    }
}
