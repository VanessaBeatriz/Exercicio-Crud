package com.vb.exercicio.controllers;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/autor")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @PostMapping
    public AutorModel criarAutor(@RequestBody AutorModel autorModel){
        return autorService.criarAutor(autorModel);
    }

    @GetMapping
    public List<AutorModel> listarAutor(){
        return autorService.listarAutor();
    }
    //ResponseEntity
    public ResponseEntity<AutorModel> buscarId(@PathVariable long id){
        return autorService.buscarAutor(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarAutor(@PathVariable Long id){
        autorService.deletarAutor(id);
    }

}
