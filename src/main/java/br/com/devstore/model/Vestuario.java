    package br.com.devstore.model;

    import br.com.devstore.interfaces.Promocional;

    public class Vestuario extends Produto implements Promocional {
        
        private String tamanho;
        private String cor;
        private String material;
        private double desconto;

    public Vestuario(int codigo, String nome, double preco,
            int quantidade, String tamanho, String cor,
            String material, double desconto) {

        super(codigo, nome, preco, quantidade);
        this.tamanho = tamanho;
        this.cor = cor;
        this.material = material;
        setDesconto(desconto);
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public double getDesconto() {
        return desconto;
    }

    public void setDesconto(double desconto) {
        if (desconto >= 0 && desconto <= 100) {
            this.desconto = desconto;
        }
    }

    @Override
    public double calcularPrecoFinal() {
        return getPreco() - (getPreco() * desconto / 100);
    }
    @Override
    public void aplicarCupomDesconto(double percentual) {
        setDesconto(percentual);
}
}
