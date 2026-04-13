package com.gerenciador_de_pedidos.model;

public class Produto {
    private int idProduto;
    private String nomeProduto;
    private double precoProduto;
    
    
    
    public Produto(int idProduto, String nomeProduto, double precoProduto){
        this.idProduto = idProduto;
        this.nomeProduto = nomeProduto;
        this.precoProduto = precoProduto;
    }

    public int getIdProduto(){
        return idProduto;
    }

    public String getNomeProduto(){
        return nomeProduto;
    }

    public double getPrecoProduto(){
        return precoProduto;
    }

    public void setNomeProduto(String nomeProduto){
        this.nomeProduto = nomeProduto;
    }

    public void setPrecoProduto(double precoProduto){
        this.precoProduto = precoProduto;
    }


}
