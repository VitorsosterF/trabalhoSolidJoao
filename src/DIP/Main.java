package DIP;

public class Main {
    public static void main(String[] args) {
        ServicoNotificacao s1 = new ServicoNotificacao(new Email());
        ServicoNotificacao s2 = new ServicoNotificacao(new SMS());
        ServicoNotificacao s3 = new ServicoNotificacao(new WhatsApp());

        s1.notificarCliente();
        s2.notificarCliente();
        s3.notificarCliente();
    }
}
