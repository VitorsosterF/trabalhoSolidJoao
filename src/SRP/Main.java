public class Main {
    public static void main(String[] args) {
        Pedido pedido = new Pedido(1, "Hamburguer Duplo");

        PedidoRepository repository = new PedidoRepository();
        PedidoView view = new PedidoView();

        repository.salvar(pedido);
        view.mostrar(pedido);
    }
}
