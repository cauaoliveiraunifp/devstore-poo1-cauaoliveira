package br.com.devstore.main;

import br.com.devstore.model.Produto;
import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Vestuario;
import br.com.devstore.service.GerenciadorEstoque;
import java.util.Scanner;
import br.com.devstore.repository.GerenciadorArquivo;
import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.service.GalpaoEstoque;


public class PrincipalDevStore {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        GerenciadorEstoque estoque = new GerenciadorEstoque();
        
        GerenciadorArquivo arquivo = new GerenciadorArquivo();
        estoque.getProdutos().addAll(arquivo.carregarProdutos());
        
        GalpaoEstoque galpao = new GalpaoEstoque();
        
        int opcao;

        do {
            System.out.println("\n===== DEVSTORE =====");
            System.out.println("1 - Cadastrar eletronico");
            System.out.println("2 - Cadastrar vestuario");
            System.out.println("3 - Listar produtos");
            System.out.println("4 - Buscar produto");
            System.out.println("5 - Alocar produto no galpao");
            System.out.println("6 - Exibir mapa do galpao");
            System.out.println("7 - Ordenar por preco");
            System.out.println("8 - Ordenar por nome");
            System.out.println("9 - Exibir detalhes dos produtos");
            System.out.println("10 - Remover produto");
            System.out.println("11 - Verificar disponibilidade");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opcao: ");

            opcao = entrada.nextInt();
            entrada.nextLine();
            
           try {
            switch (opcao) {
                case 1:
                case 2:
                    System.out.print("Codigo: ");
                    int codigo = entrada.nextInt();
                    entrada.nextLine();

                    System.out.print("Nome: ");
                    String nome = entrada.nextLine();

                    System.out.print("Preco: ");
                    double preco = entrada.nextDouble();

                    System.out.print("Quantidade: ");
                    int quantidade = entrada.nextInt();
                    entrada.nextLine();

                    if (opcao == 1) {
                        System.out.print("Garantia em meses: ");
                        int garantia = entrada.nextInt();
                        entrada.nextLine();

                        System.out.print("Voltagem: ");
                        String voltagem = entrada.nextLine();

                        System.out.print("Taxa de importacao (%): ");
                        double taxa = entrada.nextDouble();

                        estoque.cadastrarProduto(new Eletronico(
                                codigo, nome, preco, quantidade,
                                garantia, voltagem, taxa));
                    } else {
                        System.out.print("Tamanho: ");
                        String tamanho = entrada.nextLine();

                        System.out.print("Cor: ");
                        String cor = entrada.nextLine();

                        System.out.print("Material: ");
                        String material = entrada.nextLine();

                        System.out.print("Desconto (%): ");
                        double desconto = entrada.nextDouble();

                        estoque.cadastrarProduto(new Vestuario(
                                codigo, nome, preco, quantidade,
                                tamanho, cor, material, desconto));
                    }
                    break;

                case 3:
                    estoque.listarProdutos();
                    break;

                case 4:
                    System.out.print("Informe o codigo: ");
                    int busca = entrada.nextInt();

                    Produto produto = estoque.buscarProdutoPorCodigo(busca);

                    if (produto != null) {
                        System.out.println("Nome: " + produto.getNome());
                        System.out.println("Preco: " + produto.calcularPrecoFinal());
                        System.out.println("Quantidade: " + produto.getQuantidade());
                    } else {
                        System.out.println("Produto nao encontrado.");
                    }
                    break;
                 case 5:
                     System.out.print("Codigo do produto: ");
                     int codigoGalpao = entrada.nextInt();

                      Produto p = estoque.buscarProdutoPorCodigo(codigoGalpao);

                    if (p != null) {
                        System.out.print("Corredor (0 a 2): ");
                        int corredor = entrada.nextInt();

                        System.out.print("Prateleira (0 a 3): ");
                        int prateleira = entrada.nextInt();

                        galpao.alocarProduto(p, corredor, prateleira);
                    } else {
                        System.out.println("Produto nao encontrado.");
                    }
                    break;

               case 6:
                   galpao.exibirMapaGalpao();
                  
                   break;
   
               case 7:
                   estoque.ordenarPorPreco();
                   break;

               case 8:
                   estoque.ordenarPorNome();
                   break;
                case 9:
                    estoque.exibirDetalhes();
                    break;
                case 10:
                    System.out.print("Digite o codigo do produto: ");
                    int codigoRemover = entrada.nextInt();
                    entrada.nextLine();

                    estoque.removerProduto(codigoRemover);
                    break;
                case 11:
                    
                    System.out.print("Digite o codigo do produto: ");
                    int codigoVerificar = entrada.nextInt();
                    entrada.nextLine();

                    estoque.verificarEstoque(codigoVerificar);
                    System.out.println("Produto disponivel em estoque.");
                    break;    
                case 0:
                    arquivo.salvarProdutos(estoque.getProdutos());
                    System.out.println("Sistema encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
            } catch (CodigoInvalidoException | EstoqueEsgotadoException e) {
    System.out.println("Erro: " + e.getMessage());
}

        } while (opcao != 0);

        entrada.close();
    }
}
