package com.gerenciador_de_pedidos.services;

import com.gerenciador_de_pedidos.model.Cliente;


import java.util.*;

import javax.management.RuntimeErrorException;



public class ClenteService {
    private List<Cliente> clientes = new ArrayList<>();

    public void cadastrarCliente(final int idCliente, final String nomeCliente, final String telefoneCliente){
        
        Cliente cliente = new Cliente(idCliente, nomeCliente, telefoneCliente);
        clientes.add(cliente);
    }

    public List<Cliente> listarClientes(){
      
        return clientes.stream().toList();
    }

    public String buscarCliente(int idCliente){
       return clientes.stream()
        .filter(c -> c.getId() == idCliente)
        .map(c -> c.getNome())
        .findFirst()
        .orElseThrow(()-> new RuntimeException("Cliente não encontrado!"));
        
    }
}
