package com.gerenciador_de_pedidos.model;


import java.util.List;
import java.time.LocalDate;
import java.util.ArrayList;

public class Pedido {
    private int numero;
    private Cliente cliente;
    private List<ItemPedido> itens;
    private StatusPedido status;
    private LocalDate date;

    public Pedido(int numero, Cliente cliente, StatusPedido status, LocalDate date, List<ItemPedido> itens){
      
        this.numero = numero;
        this.cliente = cliente;
        this.status = status;
        this.date = date;
        this.itens = new ArrayList<>(itens);
    }

    public double getTotalPedido(){

        return this.itens.stream().mapToDouble(item -> item.getSubTotal()).sum();
    }
   
    
}

//Implementei metodo que mostra o valor total dos pedidos, retornando um double.
//o uso de um novo arraylist no objeto é para criar um espaço especifico de itens para esse objeto.
