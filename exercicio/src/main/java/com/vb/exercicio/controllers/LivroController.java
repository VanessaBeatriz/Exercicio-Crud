package com.vb.exercicio.controllers;

import com.vb.exercicio.models.LivroModel;
import com.vb.exercicio.services.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/livro")
public class LivroController {

    @Autowired
    private LivroService livroService;

    @PostMapping
    public LivroModel criarLivro(@RequestBody LivroModel livroModel){
        return livroService.criarLivro(livroModel);
    }

    @GetMapping
    public List<LivroModel> listarLivro(){
        return livroService.listarLivro();
    }

    //Get para a busca de livor por id;
    @GetMapping
    public ResponseEntity<LivroModel> buscarId(@PathVariable Long id){
        return livroService.buscarLivro(id)
                .map(ResponseEntity::ok) //retirna 200 ok
                .orElse(ResponseEntity.notFound().build()); // retorna 404 Not Found
    }

    public void deletarLivro(@PathVariable Long id){
        livroService.deletarLivro(id);
    }

}
