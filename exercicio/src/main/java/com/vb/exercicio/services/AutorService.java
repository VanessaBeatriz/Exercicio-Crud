package com.vb.exercicio.services;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.repostitories.AutorRespository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class AutorService {

    @Autowired
    private AutorRespository autorRespository;

    public AutorModel criarAutor(AutorModel autorModel){
        return autorRespository.save(autorModel);
    }

    public List<AutorModel> listarAutor(){
        return autorRespository.findAll();
    }

    public Optional<AutorModel> buscarAutor(Long id){
        return autorRespository.findById(id);
    }

    public void deletarAutor(Long id){
        autorRespository.deleteById(id);
    }

}
