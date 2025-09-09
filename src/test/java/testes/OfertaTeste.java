/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testes;

/**
 *
 * @author Aluno
 */

import leilao.Usuario;
import leilao.Oferta;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class OfertaTeste {

    @Test
    public void deveRejeitarValorZeroOuNegativo() {
        Usuario c = new Usuario("João", 20);
        assertThrows(IllegalArgumentException.class, () -> new Oferta(c, 0));
        assertThrows(IllegalArgumentException.class, () -> new Oferta(c, -10));
    }

    @Test
    public void deveRejeitarClienteNulo() {
        assertThrows(NullPointerException.class, () -> new Oferta(null, 10));
    }
}
