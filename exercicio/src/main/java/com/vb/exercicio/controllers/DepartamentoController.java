package com.vb.exercicio.controllers;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.DepartamentoModel;
import com.vb.exercicio.services.AutorService;
import com.vb.exercicio.services.DepartamentoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/departamento")
public class DepartamentoController {

    @Autowired
    private DepartamentoService departamentoService;

    @PostMapping
    public DepartamentoModel criarDepartamento(@RequestBody DepartamentoModel departamentoModel){
        return departamentoService.criarDepartamento(departamentoModel);
    }

    @GetMapping
    public List<DepartamentoModel> listarDepartamento(){
        return departamentoService.listarDepartamento();
    }
    //ResponseEntity
    public ResponseEntity<DepartamentoModel> buscarId(@PathVariable long id){
        return departamentoService.buscarDepartamento(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarDepartamento(@PathVariable Long id){
        departamentoService.deletarDepartamento(id);
    }


}
