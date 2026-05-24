public class PedidoView {
    public void mostrar(Pedido pedido){
        System.out.println("Pedido: " + pedido.getNumero());
        System.out.println("Descricao: " + pedido.getDescricao());
    }
}
