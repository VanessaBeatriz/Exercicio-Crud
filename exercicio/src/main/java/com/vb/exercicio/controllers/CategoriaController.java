package com.vb.exercicio.controllers;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.CategoriaModel;
import com.vb.exercicio.services.AutorService;
import com.vb.exercicio.services.CategoriaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @PostMapping
    public CategoriaModel criarCategoria(@RequestBody CategoriaModel categoriaModel){
        return categoriaService.criarCategoria(categoriaModel);
    }

    @GetMapping
    public List<CategoriaModel> listarCategoria(){
        return categoriaService.listarCategoria();
    }
    //ResponseEntity
    public ResponseEntity<CategoriaModel> buscarCategoria(@PathVariable long id){
        return categoriaService.buscarCategoria(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarAutor(@PathVariable Long id){
        categoriaService.deletarAutor(id);
    }


}
