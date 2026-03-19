package com.vb.exercicio.controllers;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.ProjetoModel;
import com.vb.exercicio.services.AutorService;
import com.vb.exercicio.services.ProjetoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/projeto")
public class ProjetoController {


    @Autowired
    private ProjetoService projetoService;

    @PostMapping
    public ProjetoModel criarProjeto(@RequestBody ProjetoModel projetoModel){
        return projetoService.criarProjeto(projetoModel);
    }

    @GetMapping
    public List<ProjetoModel> listarProjeto(){
        return projetoService.listarProjeto();
    }
    //ResponseEntity
    public ResponseEntity<ProjetoModel> buscarId(@PathVariable long id){
        return projetoService.buscarProjeto(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarProjeto(@PathVariable Long id){
        projetoService.deletarProjeto(id);
    }


}
