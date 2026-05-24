package OCP;

public class Pix implements FormaPagamento {
    public void processar(double valor){
        System.out.println("R$" + valor + " pago com PIX.");
    }
}
