package com.vb.exercicio.services;

import com.vb.exercicio.models.CategoriaModel;
import com.vb.exercicio.repostitories.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class CategoriaService {


    @Autowired
    private CategoriaRepository categoriaRepository;

    public CategoriaModel criarCategoria(CategoriaModel autorModel){
        return categoriaRepository.save(autorModel);
    }

    public List<CategoriaModel> listarCategoria(){
        return categoriaRepository.findAll();
    }

    public Optional<CategoriaModel> buscarCategoria(Long id){
        return categoriaRepository.findById(id);
    }

    public void deletarAutor(Long id){
        categoriaRepository.deleteById(id);
    }


}
