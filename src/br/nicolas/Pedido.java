package br.nicolas;

public class Pedido {
    private int numeroPedido;
    private Cliente cliente;
    private int index;
    private ItemPedido[] itens;
    private String status;

    public Pedido(int numeroPedido, Cliente cliente) {
        this.numeroPedido = numeroPedido;
        this.cliente = cliente;
        this.itens = new ItemPedido[20];
        this.index = 0;
        this.status = "ABERTO";
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public void setNumeroPedido(int numeroPedido) {
        this.numeroPedido = numeroPedido;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public ItemPedido[] getItens() {
        return itens;
    }

    public void setItens(ItemPedido[] itens) {
        this.itens = itens;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDados(){
        String aux = "";
        for(int i = 0; i < this.index; i++){
            aux += " | " + this.itens[i].getDados();
        }
        return this.numeroPedido + " | " + this.cliente.getDados() + aux + "Total: "+ calcularTotal();
    }

    public void adicionarItem(ItemPedido item){
        if(this.index < this.itens.length-1){
            this.itens[this.index++] = item;
        }
    }

    public double calcularTotal(){
        double total = 0;
        for(int i = 0; i < this.index; i++){
            total += this.itens[i].calcularSubtotal();
        }
        return total;
    }
}
