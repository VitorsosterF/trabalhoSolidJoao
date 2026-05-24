package OCP;

public class Dinheiro implements FormaPagamento {
    public void processar(double valor){
        System.out.println("R$" + valor + " pago em Dinheiro.");
    }
}
