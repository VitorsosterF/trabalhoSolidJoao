package ISP;

public class Entregador implements GestaoEntregas, Notificavel {
    public void gerenciarEntrega(){
        System.out.println("Entrega em andamento!");
    }
    public void enviarNotificacao(){
        System.out.println("Notificacao de entrega enviada!");
    }
}
