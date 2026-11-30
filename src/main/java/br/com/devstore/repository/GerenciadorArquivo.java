package br.com.devstore.repository;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Vestuario;

public class GerenciadorArquivo {

    private final String arquivo = "dados/estoque_devstore.txt";

    public void salvarProdutos(ArrayList<Produto> produtos) {

        File pasta = new File("dados");
        pasta.mkdirs();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(arquivo))) {

            for (Produto p : produtos) {

                String linha = p.getCodigo() + ";" +
                        p.getNome() + ";" +
                        p.getPreco() + ";" +
                        p.getQuantidade();

                if (p instanceof Eletronico) {
                    Eletronico e = (Eletronico) p;

                    writer.write("Eletronico;" + linha + ";" +
                            e.getGarantia() + ";" +
                            e.getVoltagem() + ";" +
                            e.getTaxaImportacao());

                } else if (p instanceof Vestuario) {
                    Vestuario v = (Vestuario) p;

                    writer.write("Vestuario;" + linha + ";" +
                            v.getTamanho() + ";" +
                            v.getCor() + ";" +
                            v.getMaterial() + ";" +
                            v.getDesconto());
                }

                writer.newLine();
            }

            System.out.println("Estoque salvo com sucesso!");

        } catch (IOException e) {
            System.out.println("Erro ao salvar estoque: " + e.getMessage());
        }
    }

    public ArrayList<Produto> carregarProdutos() {

        ArrayList<Produto> produtos = new ArrayList<>();

        File file = new File(arquivo);

        if (!file.exists()) {
            return produtos;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {

            String linha;

            while ((linha = reader.readLine()) != null) {

                String[] dados = linha.split(";", -1);

                int codigo = Integer.parseInt(dados[1]);
                String nome = dados[2];
                double preco = Double.parseDouble(dados[3]);
                int quantidade = Integer.parseInt(dados[4]);

                if (dados[0].equals("Eletronico")) {

                    int garantia = Integer.parseInt(dados[5]);
                    String voltagem = dados[6];
                    double taxa = Double.parseDouble(dados[7]);

                    produtos.add(new Eletronico(codigo, nome,
                            preco, quantidade, garantia, voltagem, taxa));

                } else if (dados[0].equals("Vestuario")) {

                    String tamanho = dados[5];
                    String cor = dados[6];
                    String material = dados[7];
                    double desconto = Double.parseDouble(dados[8]);

                    produtos.add(new Vestuario(codigo, nome,
                            preco, quantidade, tamanho, cor,
                            material, desconto));
                }
            }

            System.out.println("Estoque carregado com sucesso!");

        } catch (IOException | RuntimeException e) {
            System.out.println("Erro ao carregar estoque: " + e.getMessage());
        }

        return produtos;
    }
}