package br.com.devstore.service;

import br.com.devstore.model.Produto;
import java.util.ArrayList;

public class OrdenadorEstoque {

    public void ordenarEstoquePorPreco(ArrayList<Produto> produtos) {

    int total = produtos.size();

    for (int i = 0; i < total - 1; i++) {
        for (int j = 0; j < total - 1 - i; j++) {

            if (produtos.get(j).calcularPrecoFinal() >
                    produtos.get(j + 1).calcularPrecoFinal()) {

                Produto aux = produtos.get(j);
                produtos.set(j, produtos.get(j + 1));
                produtos.set(j + 1, aux);
            }
        }
    }
}
    public void ordenarEstoquePorNome(ArrayList<Produto> produtos) {
    int total = produtos.size();

    for (int i = 0; i < total - 1; i++) {

        int menor = i;

        for (int j = i + 1; j < total; j++) {

            if (produtos.get(j).getNome().compareToIgnoreCase(
                    produtos.get(menor).getNome()) < 0) {

                menor = j;
            }
        }

        Produto aux = produtos.get(i);
        produtos.set(i, produtos.get(menor));
        produtos.set(menor, aux);
    }
}
}
