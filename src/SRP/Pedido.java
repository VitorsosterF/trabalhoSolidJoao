public class Pedido {
    private int numero;
    private String descricao;

    public Pedido(int numero, String descricao){
        this.numero = numero;
        this.descricao = descricao;
    }

    public int getNumero(){
        return numero;
    }

    public String getDescricao(){
        return descricao;
    }
}
