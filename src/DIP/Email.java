package DIP;

public class Email implements MeioNotificacao {
    public void notificar(String mensagem){
        System.out.println("[Email] " + mensagem);
    }
}
