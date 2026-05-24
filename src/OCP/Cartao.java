package OCP;

public class Cartao implements FormaPagamento {
    public void processar(double valor){
        System.out.println("R$" + valor + " pago com Cartao.");
    }
}
