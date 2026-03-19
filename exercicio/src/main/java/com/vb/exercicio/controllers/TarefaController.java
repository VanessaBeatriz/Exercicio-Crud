package com.vb.exercicio.controllers;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.TarefaModel;
import com.vb.exercicio.services.AutorService;
import com.vb.exercicio.services.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/tarefa")
public class TarefaController {

    @Autowired
    private TarefaService tarefaService;

    @PostMapping
    public TarefaModel criarTarefa(@RequestBody TarefaModel tarefaModel){
        return tarefaService.criarTarefa(tarefaModel);
    }

    @GetMapping
    public List<TarefaModel> listarTarefa(){
        return tarefaService.listarTarefa();
    }
    //ResponseEntity
    public ResponseEntity<TarefaModel> buscarId(@PathVariable long id){
        return tarefaService.buscarTarefa(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarTarefa(@PathVariable Long id){
        tarefaService.deletarTarefa(id);
    }


}
