/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package leilao;

/**
 *
 * @author Aluno
 */

public class Analista {

    private double maiorLance = Double.NEGATIVE_INFINITY;
    private double menorLance = Double.POSITIVE_INFINITY;
    private boolean avaliado = false;

    public void avaliar(Venda leilao) {
        if (leilao.getLances().isEmpty()) {
            throw new IllegalArgumentException("Nao ha lances para avaliar");
        }
        for (Oferta l : leilao.getLances()) {
            double v = l.getValorLance();
            if (v > maiorLance) maiorLance = v;
            if (v < menorLance) menorLance = v;
        }
        avaliado = true;
    }

    public double maiorLance() {
        if (!avaliado) throw new IllegalStateException("Venda ainda nao foi avaliado");
        return maiorLance;
    }

    public double menorLance() {
        if (!avaliado) throw new IllegalStateException("Venda ainda nao foi avaliado");
        return menorLance;
    }
}

