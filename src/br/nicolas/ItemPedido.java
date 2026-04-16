package br.nicolas;

import java.text.DecimalFormat;

public class ItemPedido {
    static DecimalFormat df = new DecimalFormat("#,##0.00");
    private String nomeProduto;
    private double precoUnitario;
    private int quantidade;

    public ItemPedido(String nomeProduto, double precoUnitario, int quantidade) {
        this.nomeProduto = nomeProduto;
        this.precoUnitario = precoUnitario;
        this.quantidade = quantidade;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        this.precoUnitario = precoUnitario;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public String getDados(){
        return this.nomeProduto + " | Quantidade: " + this.quantidade + " | Unitário: R$ "+ this.precoUnitario + " | Subtotal: R$ " + df.format(calcularSubtotal()) + "\n";
    }

    public double calcularSubtotal(){
        return this.precoUnitario * this.quantidade;
    }
}
