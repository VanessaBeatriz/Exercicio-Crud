package com.vb.exercicio.services;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.TarefaModel;
import com.vb.exercicio.repostitories.AutorRespository;
import com.vb.exercicio.repostitories.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class TarefaService {


    @Autowired
    private TarefaRepository tarefaRepository;

    public TarefaModel criarTarefa(TarefaModel tarefaModel){
        return tarefaRepository.save(tarefaModel);
    }

    public List<TarefaModel> listarTarefa(){
        return tarefaRepository.findAll();
    }

    public Optional<TarefaModel> buscarTarefa(Long id){
        return tarefaRepository.findById(id);
    }

    public void deletarTarefa(Long id){
        tarefaRepository.deleteById(id);
    }


}
