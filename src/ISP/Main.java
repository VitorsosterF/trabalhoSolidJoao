package ISP;

public class Main {
    public static void main(String[] args) {
        Entregador entregador = new Entregador();
        entregador.gerenciarEntrega();
        entregador.enviarNotificacao();

        Sistema sistema = new Sistema();
        sistema.gerenciarPedido();
        sistema.gerenciarEntrega();
        sistema.gerarRelatorio();
        sistema.enviarNotificacao();
    }
}
