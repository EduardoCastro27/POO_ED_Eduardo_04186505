package projetouniversidade4;

public class Carro extends Veiculo {
    private int quantidadePortas;

    public Carro(String marca, String modelo, int quantidadePortas) {
        super(marca, modelo);
        this.quantidadePortas = quantidadePortas;
    }

    void exibirInfo() {
        super.exibirInfo();
        System.out.println("Quantidade de portas: " + quantidadePortas);
        System.out.println("");
    }
}
