public class Produto {

    String nome;
    Double preco;
    int estoque;

    // Realiza a venda reduzindo o estoque. Rejeita se a quantidade superar o estoque disponível.
    void vender(int quantidade) {
        if (quantidade <= estoque) {
            this.estoque -= quantidade;
            System.out.printf("\n|| Você vendeu %d %s. Por €%.2f ||\n|| Estoque atualizado para: %d || ", quantidade, this.nome, (this.preco * quantidade), this.estoque);
        } else {
            System.out.printf("Desculpe, mas o estoque é de apenas: %d", this.estoque);
        }
    }

    // Adiciona unidades ao estoque. Rejeita valores negativos.
    void repor(int reposicao) {
        if (reposicao < 0) {
            System.out.println("Digite uma quantidade válida para repor o estoque.");
        } else {
            this.estoque += reposicao;
            System.out.printf("\n || Você adicionou %d ao estoque. || \n|| Novo estoque de %s: %d || \n|| Valor de estoque bruto: €%.2f||", reposicao, this.nome, this.estoque, (this.preco * this.estoque));
        }
    }

    // Aplica desconto percentual ao preço. Limitado entre 1% e 50%.
    void aplicarDesconto(double desconto) {
        if (desconto > 0 && desconto <= 50) {
            this.preco = this.preco - (this.preco * desconto / 100);
            System.out.printf("|| Desconto de %.0f%% aplicado! Novo preço: €%.2f ||", desconto, this.preco);
        } else {
            System.out.println("Desculpe, o desconto tem que ser um valor entre 1% e 50%.");
        }
    }

    // Exibe os dados atuais do produto: nome, preço e estoque.
    void exibirDados() {
        System.out.printf("\n|| Produto: %s || \n|| Preço: €%.2f || \n|| Estoque: %d ||", nome, preco, estoque);
    }
}