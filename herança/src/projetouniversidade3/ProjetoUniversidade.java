package projetouniversidade3;

public class ProjetoUniversidade {
    public static void main(String[] args) {
        Fornecedor forn = new Fornecedor("Atacadão", "Bernado Saião", "(91) 99197-34570", 10000, 2000);
        
        System.out.println("Nome: " + forn.getNome());
        System.out.println("Endereço: " + forn.getEndereco());
        System.out.println("Telefone: " + forn.getTelefone());
        System.out.println("Credito: R$ " + forn.getValorCredito());
        System.out.println("Divida: R$ " + forn.getValorDivida());
        System.out.println("Saldo disponivel: R$ " + forn.obterSaldo());
    }
}