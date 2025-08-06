import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class Principal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean produtoEncontrado;
        double saldo;
        String produto;
        int opcao;

        var produto1 = new Produtos("Camisa", 200);
        var produto2 = new Produtos("Calça", 300);
        var produto3 = new Produtos("Blusa", 550);

        ArrayList<Produtos> listaDeProdutos = new ArrayList<>();

        listaDeProdutos.add(produto1);
        listaDeProdutos.add(produto2);
        listaDeProdutos.add(produto3);

        var listaDeComprados = new ArrayList<Produtos>();

        System.out.println("++++++++++++++++++++++++++++++++++++++++");
        System.out.println("Produtos disponíveis:\n");
        for (Produtos p : listaDeProdutos){
            System.out.printf("Nome do produto: %s - Preço: R$%.2f%n", p.getNome(), p.getPreco());
        }
        System.out.println("++++++++++++++++++++++++++++++++++++++++\n");

        System.out.println("Digite o limite do cartão: ");
        saldo = sc.nextDouble();
        sc.nextLine();

        do {
            produtoEncontrado = false;

            System.out.println("Digite a descrição da compra: ");
            produto = sc.nextLine();

            for (Produtos p : listaDeProdutos) {
                if (p.getNome().equalsIgnoreCase(produto)) {
                    produtoEncontrado = true;
                    if (p.compraProduto(saldo)) {   // verifica se pode comprar
                        saldo -= p.getPreco();       // atualiza saldo
                        listaDeComprados.add(p);     // adiciona na lista só se comprou
                    }
                    break;
                }
            }

            while (!produtoEncontrado) {
                System.out.println("Produto não encontrado. Tente novamente: ");
                produto = sc.nextLine();

                for (Produtos p : listaDeProdutos) {
                    if (p.getNome().equalsIgnoreCase(produto)) {
                        produtoEncontrado = true;
                        if (p.compraProduto(saldo)) {
                            saldo -= p.getPreco();
                            listaDeComprados.add(p);
                        }
                        break;
                    }
                }
            }

            System.out.println("Digite 0 para sair ou 1 para continuar: ");
            opcao = sc.nextInt();
            sc.nextLine();

        } while (opcao !=0);

        listaDeComprados.sort(Comparator.comparingDouble(Produtos::getPreco));

        System.out.println("compras Realizadas:");
        for (Produtos p : listaDeComprados){
            System.out.printf("""
                    %n%s - %.2f
                    """, p.getNome(), p.getPreco());
        }
        System.out.println("\nsaldo do cartão: R$" + saldo);


    }

}
