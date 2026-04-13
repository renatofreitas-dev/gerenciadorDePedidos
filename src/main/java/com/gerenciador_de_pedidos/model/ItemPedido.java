package com.gerenciador_de_pedidos.model;



public class ItemPedido{
    private Produto produto;
    private int quantidade;
    private double subTotal;

    public ItemPedido(Produto produto, int quantidade){
        this.produto = produto;
        this.quantidade = quantidade;
        this.subTotal = produto.getPrecoProduto() * quantidade;
    }

    public double getSubTotal(){
        return subTotal;
    }



}