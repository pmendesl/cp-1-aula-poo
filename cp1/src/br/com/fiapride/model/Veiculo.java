package br.com.fiapride.model;

public class Veiculo {
    private String individuo;
    private String placa;
    private double gas;

    public Veiculo(String individuo, String placa, double gas) {
        this.individuo = individuo;
        this.placa = placa;
        this.gas = gas;
    }

    public void adicionar(double v) {
        this.gas += v;
    }

    public void gastar(double v) {
        if (this.gas - v >= 0) {
            this.gas -= v;
        } else {
            System.out.println("Gás insuficiente.");
        }
    }

    public String getIndividuo() {
        return individuo;
    }

    public void setIndividuo(String individuo) {
        this.individuo = individuo;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public double getGas() {
        return gas;
    }

    public void setGas(double gas) {
        this.gas = gas;
    }
}
