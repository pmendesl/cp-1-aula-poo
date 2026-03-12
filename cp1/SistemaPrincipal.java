package br.com.fiapride.main;

import br.com.fiapride.model.Veiculo;

public class SistemaPrincipal {
    public static void main(String[] args) {
        Veiculo v1 = new Veiculo("Carlos", "ABC-1234", 0.0);

        v1.adicionar(50.0);
        v1.gastar(100.0);

        System.out.println("Dono: " + v1.getIndividuo() + " | Placa: " + v1.getPlaca() + " | Gás: " + v1.getGas());
    }
}