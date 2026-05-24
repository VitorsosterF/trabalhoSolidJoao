package DIP;

public class ServicoNotificacao {
    private MeioNotificacao meio;

    public ServicoNotificacao(MeioNotificacao meio){
        this.meio = meio;
    }

    public void notificarCliente(){
        meio.notificar("Pedido a caminho!");
    }
}
