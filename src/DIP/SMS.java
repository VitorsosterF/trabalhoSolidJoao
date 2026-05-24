package DIP;

public class SMS implements MeioNotificacao {
    public void notificar(String mensagem){
        System.out.println("[SMS] " + mensagem);
    }
}
