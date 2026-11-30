package br.com.devstore.service;

import br.com.devstore.model.Produto;

public class GalpaoEstoque {

    private Produto[][] galpao = new Produto[3][4];

    public void alocarProduto(Produto p, int corredor, int prateleira) {

        if (p == null) {
            System.out.println("Produto invalido.");
            return;
        }

        if (corredor < 0 || corredor >= galpao.length ||
                prateleira < 0 || prateleira >= galpao[corredor].length) {

            System.out.println("Posicao invalida.");
            return;
        }

        if (galpao[corredor][prateleira] != null) {
            System.out.println("Posicao ocupada.");
        } else {
            galpao[corredor][prateleira] = p;
            System.out.println("Produto alocado com sucesso!");
        }
    }

    public void exibirMapaGalpao() {

        System.out.println("\n===== MAPA DO GALPAO =====");

        for (int i = 0; i < galpao.length; i++) {

            System.out.print("Corredor " + i + ": ");

            for (int j = 0; j < galpao[i].length; j++) {

                if (galpao[i][j] == null) {
                    System.out.print("[LIVRE] ");
                } else {
                    System.out.print("[OCUPADO] ");
                }
            }

            System.out.println();
        }
    }
}
