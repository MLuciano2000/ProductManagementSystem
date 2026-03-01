import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcao = 0;

        // Criação e definição do produto
        Produto product1 = new Produto();
        product1.nome = "TV LCD FULL 4K";
        product1.preco = 1050.00;
        product1.estoque = 3000;

        do {
            System.out.println("\n || Bem-Vindo. Digite a opção desejada. ||");
            System.out.println("|| 1. Vender ||");
            System.out.println("|| 2. Repor estoque ||");
            System.out.println("|| 3. Exibir estoque ||");
            System.out.println("|| 0. Sair ||");
            opcao = scan.nextInt();

            switch (opcao) {
                case 1: {
                    // Submenu de tipo de venda
                    int opcaoVenda = 0;
                    System.out.println("|| OPÇÕES DE VENDAS ||");
                    System.out.println("1. Venda normal");
                    System.out.println("2. Venda com desconto");
                    opcaoVenda = scan.nextInt();

                    switch (opcaoVenda) {
                        case 1: {
                            System.out.println("Digite a quantidade da venda: ");
                            int quantidade = scan.nextInt();
                            product1.vender(quantidade);
                            break;
                        }
                        case 2: {
                            // Aplica desconto antes de registar a venda
                            System.out.println("Digite o valor do desconto: ");
                            double desconto = scan.nextDouble();
                            product1.aplicarDesconto(desconto);
                            System.out.println("Digite a quantidade da venda: ");
                            int quantidade = scan.nextInt();
                            product1.vender(quantidade);
                            break;
                        }
                    }
                    break;
                }
                case 2: {
                    System.out.println("Digite o valor para adicionar ao estoque.");
                    int reposicao = scan.nextInt();
                    product1.repor(reposicao);
                    break;
                }
                case 3: {
                    product1.exibirDados();
                    break;
                }
                case 0: {
                    System.out.println("Saindo...");
                    break;
                }
                default: {
                    System.out.println("Opção inválida.");
                    break;
                }
            }
        } while (opcao != 0);
    }
}