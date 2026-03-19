package com.vb.exercicio.services;

import com.vb.exercicio.models.ProdutoModel;
import com.vb.exercicio.repostitories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produtoModel){
        return produtoRepository.save(produtoModel);
    }

    public List<ProdutoModel> listarProduto(){
        return produtoRepository.findAll();
    }

    public Optional<ProdutoModel> buscarProduto(Long id){
        return produtoRepository.findById(id);
    }

    public void deletarProduto(Long id){
        produtoRepository.deleteById(id);
    }

}
