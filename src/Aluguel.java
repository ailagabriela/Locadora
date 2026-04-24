package model;

public class Aluguel {
    Cliente cliente;
    Filme filme;
    int dias;

    public Aluguel(Cliente cliente, Filme filme, int dias) {
        this.cliente = cliente;
        this.filme = filme;
        this.dias = dias;
    }

    public double valor(){
        double valor = dias;
            if (dias > 29) {
                valor = valor - 10;
            }
            return valor;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Filme getFilme() {
        return filme;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public int getDias() {
        return dias;
    }

    public void setDias(int dias) {
        this.dias = dias;
    }
}
