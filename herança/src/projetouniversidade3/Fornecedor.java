package projetouniversidade3;

public class Fornecedor extends Pessoa {
    double valorCredito;
    double valorDivida;
    
    public Fornecedor(String nome, String endereco, String telefone, double valorCredito, double valorDivida) {
        super(nome, endereco, telefone);
        this.valorCredito = valorCredito;
        this.valorDivida = valorDivida;

    }

    public double getValorCredito() {
        return valorCredito;
    }
    public double getValorDivida() {
        return valorDivida;
    }
    void setValorCredito(double valorCredito) {
        this.valorCredito = valorCredito;
    }
    void setValorDivida(double valorDivida) {
        this.valorDivida = valorDivida;
    }

    public double obterSaldo() {
        return valorCredito - valorDivida;
    }
}
