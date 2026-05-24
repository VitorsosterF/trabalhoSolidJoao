package OCP;

public class Main {
    public static void main(String[] args) {
        FormaPagamento p1 = new Cartao();
        FormaPagamento p2 = new Pix();
        FormaPagamento p3 = new Dinheiro();

        p1.processar(80);
        p2.processar(45);
        p3.processar(15);
    }
}
