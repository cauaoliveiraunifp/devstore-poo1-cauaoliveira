    package br.com.devstore.model;

    import br.com.devstore.interfaces.Vendavel;

    public class Eletronico extends Produto implements Vendavel {

    private int garantia;
    private String voltagem;
    private double taxaImportacao;

    public Eletronico(int codigo, String nome, double preco,
            int quantidade, int garantia, String voltagem,
            double taxaImportacao) {

        super(codigo, nome, preco, quantidade);
        this.garantia = garantia;
        this.voltagem = voltagem;
        this.taxaImportacao = taxaImportacao;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        if (garantia >= 0) {
            this.garantia = garantia;
        }
    }

    public String getVoltagem() {
        return voltagem;
    }

    public void setVoltagem(String voltagem) {
        this.voltagem = voltagem;
    }

    public double getTaxaImportacao() {
        return taxaImportacao;
    }

    public void setTaxaImportacao(double taxaImportacao) {
        if (taxaImportacao >= 0) {
            this.taxaImportacao = taxaImportacao;
        }
    }

    @Override
    public double calcularPrecoFinal() {
        return getPreco() + (getPreco() * taxaImportacao / 100);
    }
    @Override
    public void gerarNotaFiscal() {
        System.out.println("Nota Fiscal");
        System.out.println("Produto: " + getNome());
        System.out.println("Valor: R$ " + calcularPrecoFinal());
}
}
