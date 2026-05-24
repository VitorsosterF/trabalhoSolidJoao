package LSP;

public class Main {
    public static void main(String[] args) {
        Produto[] cardapio = { new Pizza(), new Hamburguer(), new Bebida() };

        for (Produto produto : cardapio) {
            produto.exibirPreco();
        }
    }
}
