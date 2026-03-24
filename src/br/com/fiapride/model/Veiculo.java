package br.com.fiapride.model;

public class Veiculo {

    private String dono;
    private String placa;
    private double gasolina;

    public String getDono() {
        return dono;
    }

    public void setDono(String dono) {
        this.dono = dono;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGasolina() {
        return gasolina;
    }

    public void abastecer(double valor) {
        if (valor > 0) {
            gasolina += valor;
        }
    }

    public void consumir(double valor) {
        if (valor > 0 && gasolina >= valor) {
            gasolina -= valor;
        }
    }
}