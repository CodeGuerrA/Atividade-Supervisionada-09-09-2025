/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package leilao;

/**
 *
 * @author Aluno
 */

public class Programa {
    public static void main(String[] args) {
        Item produto = new Item("PlayStation 5");
        Usuario joao = new Usuario("João", 25);
        Usuario maria = new Usuario("Maria", 30);
        Usuario ana = new Usuario("Ana", 22);

        Venda leilao = new Venda(produto);
        leilao.incluirLance(new Oferta(joao, 2500.00));
        leilao.incluirLance(new Oferta(maria, 3000.00));
        leilao.incluirLance(new Oferta(ana, 2000.00));

        Analista avaliador = new Analista();
        avaliador.avaliar(leilao);

        System.out.println("Maior lance: " + avaliador.maiorLance());
        System.out.println("Menor lance: " + avaliador.menorLance());
    }
}

