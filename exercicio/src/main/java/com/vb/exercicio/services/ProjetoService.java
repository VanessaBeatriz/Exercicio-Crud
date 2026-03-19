package com.vb.exercicio.services;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.ProjetoModel;
import com.vb.exercicio.repostitories.AutorRespository;
import com.vb.exercicio.repostitories.ProjetoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class ProjetoService {


    @Autowired
    private ProjetoRepository projetoRepository;

    public ProjetoModel criarProjeto(ProjetoModel projetoModel){
        return projetoRepository.save(projetoModel);
    }

    public List<ProjetoModel> listarProjeto(){
        return projetoRepository.findAll();
    }

    public Optional<ProjetoModel> buscarProjeto(Long id){
        return projetoRepository.findById(id);
    }

    public void deletarProjeto(Long id){
        projetoRepository.deleteById(id);
    }


}
