package com.vb.exercicio.services;

import com.vb.exercicio.models.LivroModel;
import com.vb.exercicio.repostitories.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class LivroService {

    @Autowired
    private LivroRepository livroRepository;

    public LivroModel criarLivro(LivroModel livroModel){
        return livroRepository.save(livroModel);
    }

    public List<LivroModel> listarLivro(){
        return livroRepository.findAll();
    }

    //Falta o buscar Livro, resolver mais tarde.
    public Optional<LivroModel> buscarLivro(Long id){
        return livroRepository.findById(id);
    }

    public void deletarLivro(Long id){
        livroRepository.deleteById(id);
    }

}
