/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testes;

/**
 *
 * @author Aluno
 */

import leilao.Venda;
import leilao.Item;
import leilao.Usuario;
import leilao.Oferta;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LeilaoTeste {

    @Test
    public void deveAdicionarLanceENaoPermitirEdicaoExternaDaLista() {
        Venda leilao = new Venda(new Item("Item"));
        Usuario c = new Usuario("Ana", 19);
        leilao.incluirLance(new Oferta(c, 100));

        assertEquals(1, leilao.getLances().size());
        assertThrows(UnsupportedOperationException.class, () -> leilao.getLances().add(new Oferta(c, 200)));
    }
}

