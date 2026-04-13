package com.gerenciador_de_pedidos.model;

public class Cliente {
    private int Id;
    private String nome;
    private String telefone;
    
    
    public Cliente(final int Id, final String nome, final String telefone ){
        this.Id = Id;
        this.nome = nome;
        this.telefone = telefone;
    }
    
    public int getId(){
        return Id;
    }

    public String getNome(){
        return nome;
    }

    public String getTelefone(){
        return telefone;
    }

    public void setNome(String nome){
        this.nome = nome;
    }

    public void setTelefone(String telefone){
        this.telefone = telefone;
    }
}
