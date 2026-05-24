package DIP;

public class WhatsApp implements MeioNotificacao {
    public void notificar(String mensagem){
        System.out.println("[WhatsApp] " + mensagem);
    }
}
