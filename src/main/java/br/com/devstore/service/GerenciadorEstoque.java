package br.com.devstore.service;

import java.util.ArrayList;
import br.com.devstore.exception.EstoqueEsgotadoException;
import br.com.devstore.exception.CodigoInvalidoException;
import br.com.devstore.model.Produto;
import br.com.devstore.model.Eletronico;
import br.com.devstore.model.Vestuario;

public class GerenciadorEstoque {

    private ArrayList<Produto> produtos = new ArrayList<>();
    
    public ArrayList<Produto> getProdutos() {
    return produtos;
}

    public void cadastrarProduto(Produto produto) throws CodigoInvalidoException {

    if (produto == null || produto.getCodigo() <= 0) {
        throw new CodigoInvalidoException("Produto invalido.");
    } else if (buscarProdutoPorCodigo(produto.getCodigo()) != null) {
        throw new CodigoInvalidoException("Codigo ja cadastrado.");
    } else {
        produtos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }
}              

public Produto buscarProdutoPorCodigo(int codigo) {
    for (int i = 0; i < produtos.size(); i++) {
        if (produtos.get(i).getCodigo() == codigo) {
            return produtos.get(i);
        }
    }
    return null;
}
    public void removerProduto(int codigo) throws CodigoInvalidoException {
    Produto p = buscarProdutoPorCodigo(codigo);

    if (p != null) {
        produtos.remove(p);
        System.out.println("Produto removido com sucesso!");
    } else {
        throw new CodigoInvalidoException("Produto nao encontrado.");
    }
}
    public void verificarEstoque(int codigo)
        throws CodigoInvalidoException, EstoqueEsgotadoException {

    Produto p = buscarProdutoPorCodigo(codigo);

    if (p == null) {
        throw new CodigoInvalidoException("Produto nao encontrado.");
    }

    if (p.getQuantidade() <= 0) {
        throw new EstoqueEsgotadoException("Estoque esgotado.");
    }
}
    
    public void listarProdutos() {
    if (produtos.isEmpty()) {
        System.out.println("Estoque vazio.");
    } else {
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);

            System.out.println("Codigo: " + p.getCodigo());
            System.out.println("Nome: " + p.getNome());
            System.out.println("Preco: " + p.calcularPrecoFinal());
            System.out.println("Quantidade: " + p.getQuantidade());
            System.out.println("--------------------");
        }
    }
}
        public void ordenarPorPreco() {
            OrdenadorEstoque ordenador = new OrdenadorEstoque();

            System.out.println("\nAntes da ordenacao:");
            listarProdutos();

            ordenador.ordenarEstoquePorPreco(produtos);

            System.out.println("\nDepois da ordenacao:");
            listarProdutos();
    }

        public void ordenarPorNome() {
            OrdenadorEstoque ordenador = new OrdenadorEstoque();

            System.out.println("\nAntes da ordenacao:");
            listarProdutos();

            ordenador.ordenarEstoquePorNome(produtos);

            System.out.println("\nDepois da ordenacao:");
            listarProdutos();
    }
        public void exibirDetalhes() {

    for (int i = 0; i < produtos.size(); i++) {

        Produto p = produtos.get(i);

        System.out.println("Nome: " + p.getNome());
        System.out.println("Preco final: " + p.calcularPrecoFinal());

        if (p instanceof Eletronico) {
            Eletronico e = (Eletronico) p;

            System.out.println("Garantia: " + e.getGarantia());
            System.out.println("Voltagem: " + e.getVoltagem());

        } else if (p instanceof Vestuario) {
            Vestuario v = (Vestuario) p;

            System.out.println("Tamanho: " + v.getTamanho());
            System.out.println("Material: " + v.getMaterial());
            System.out.println("Desconto: " + v.getDesconto() + "%");
        }

        System.out.println("--------------------");
        
    }
}


}

