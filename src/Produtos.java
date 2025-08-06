public class Produtos {
    private String nome;
    private double preco;

    public Produtos(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public boolean compraProduto(double saldo) {
        if (saldo >= this.getPreco()) {
            System.out.println("Compra Realizada!");
            return true;
        } else {
            System.out.println("Saldo insuficiente!");
            return false;
        }
    }

    @Override
    public String toString() {
        return "\nNome = " + nome  +
                "\nPreço = R$" + preco + "\n" ;
    }


}
