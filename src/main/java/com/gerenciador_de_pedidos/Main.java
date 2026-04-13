package com.gerenciador_de_pedidos;

import java.util.Scanner;

import com.gerenciador_de_pedidos.model.Cliente;
import com.gerenciador_de_pedidos.services.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ClenteService clienteSercice = new ClenteService();

        do{
            System.out.println("Digite uma opcao 1 cadastar 2 buscar cliente: ");
            int opc = scanner.nextInt();

            if(opc == 1){
                clienteSercice.cadastrarCliente();
                continue;
            }
            else if(opc == 2){
                System.out.println("Digite o id do cliente: ");
                int idCliente = scanner.nextInt();
                Cliente result = clienteSercice.buscarCliente(idCliente);
                
                if(result != null){
                     System.out.println("Id: " + result.getId() + " Nome: " + result.getNome() + " Telefone: " + result.getTelefone());  
                }else{
                    System.out.println("Não funciona caralho!!!");
                }


                continue;
            }
            else{
                break;
            }
        }
        while(true);
        
    }
}