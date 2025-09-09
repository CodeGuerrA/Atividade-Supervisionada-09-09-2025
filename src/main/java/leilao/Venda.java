/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package leilao;

/**
 *
 * @author Aluno
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class Venda {
    private final Item produto;
    private final List<Oferta> lances = new ArrayList<>();

    public Venda(Item produto) {
        this.produto = Objects.requireNonNull(produto, "produto nao pode ser nulo");
    }

    public void incluirLance(Oferta lance) {
        lances.add(Objects.requireNonNull(lance, "lance nao pode ser nulo"));
    }

    public Item getProduto() { return produto; }

    public List<Oferta> getLances() {
        return Collections.unmodifiableList(lances);
    }
}

