package projetouniversidade2;

public class ProjetoUniversidade {
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Carlos", "Av. Alcindo Cacela, S/N", "(91) 98134-5678");

        System.out.println("Nome: " + pessoa.getNome());
        System.out.println("Endereço: " + pessoa.getEndereco());
        System.out.println("Telefone: " + pessoa.getTelefone());

    }
}
