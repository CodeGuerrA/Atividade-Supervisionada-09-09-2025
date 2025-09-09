/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package testes;

/**
 *
 * @author Aluno
 */

import leilao.Analista;
import leilao.Usuario;
import leilao.Oferta;
import leilao.Venda;
import leilao.Item;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class AvaliadorTeste {

    private Venda leilao;
    private Analista avaliador;

    @BeforeEach
    public void iniciarCenario() {
        Item produto = new Item("PlayStation 5");

        Usuario joao = new Usuario("João", 25);
        Usuario maria = new Usuario("Maria", 30);
        Usuario ana   = new Usuario("Ana", 22);

        leilao = new Venda(produto);
        leilao.incluirLance(new Oferta(joao, 2500.00));
        leilao.incluirLance(new Oferta(maria, 3000.00));
        leilao.incluirLance(new Oferta(ana, 2000.00));

        avaliador = new Analista();
        avaliador.avaliar(leilao);
    }

    @Test
    public void testarMaiorLance() {
        assertEquals(3000.00, avaliador.maiorLance(), 0.0001);
    }

    @Test
    public void testarMenorLance() {
        assertEquals(2000.00, avaliador.menorLance(), 0.0001);
    }
}

