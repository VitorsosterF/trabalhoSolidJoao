package ISP;

public class Sistema implements GestaoPedidos, GestaoEntregas, Relatorios, Notificavel {
    public void gerenciarPedido(){
        System.out.println("Pedido gerenciado pelo sistema!");
    }
    public void gerenciarEntrega(){
        System.out.println("Entrega gerenciada pelo sistema!");
    }
    public void gerarRelatorio(){
        System.out.println("Relatorio gerado pelo sistema!");
    }
    public void enviarNotificacao(){
        System.out.println("Notificacao enviada pelo sistema!");
    }
}
