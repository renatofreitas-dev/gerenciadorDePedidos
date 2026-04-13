package com.gerenciador_de_pedidos.services;

import java.util.ArrayList;
import java.util.List;

import com.gerenciador_de_pedidos.model.Produto;

public class ProdutoService {
    private List<Produto> produtos = new ArrayList<>();

    public void cadastrarProduto(Produto produto){
        produtos.add(produto);
    }

    public Produto produtoEscolhido(int idProduto){
        return produtos.stream().filter(p -> p.getIdProduto() == idProduto).findFirst().orElseThrow(()-> new RuntimeException("Não encontrei o produto!"));
    }

    public void alterarValorProduto(int idProduto, double precoAtualizado){
       Produto produto = produtoEscolhido(idProduto);
       produto.setPrecoProduto(precoAtualizado);
    }

    public List<Produto> listarProdutos(){
        return produtos.stream().toList();
    }
}



//Implementado métodos de forma coesa respeitando o principio DRY.