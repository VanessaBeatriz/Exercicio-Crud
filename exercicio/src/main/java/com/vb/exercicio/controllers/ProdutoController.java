package com.vb.exercicio.controllers;

import com.vb.exercicio.models.ProdutoModel;
import com.vb.exercicio.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/Livro")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ProdutoModel criarProduto(@RequestBody ProdutoModel produtoModel){
        return produtoService.criarProduto(produtoModel);
    }

    @GetMapping
    public List<ProdutoModel> listarProduto(){
        return produtoService.listarProduto();
    }

    @GetMapping
    public ResponseEntity<ProdutoModel> buscarId(@PathVariable Long id){
        return produtoService.buscarProduto(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarProduto(@PathVariable Long id){
        produtoService.deletarProduto(id);
    }

}
