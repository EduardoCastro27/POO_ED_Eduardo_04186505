package projetouniversidade4;

public class ProjetoUniversidade {
    public static void main(String[] args) {
        Veiculo[] veiculos = new Veiculo[3];

        veiculos[0] = new Carro("Honda", "Civic", 4);
        veiculos[1] = new Moto("Honda", "CB 500", 500);
        veiculos[2] = new Carro("Fiat", "Uno", 4);

        for (Veiculo vei : veiculos) {
            vei.exibirInfo();
        }
    }
}
