package com.vb.exercicio.controllers;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.FornecedorModel;
import com.vb.exercicio.services.AutorService;
import com.vb.exercicio.services.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/fornecedor")
public class FornecedorController {

    @Autowired
    private FornecedorService fornecedorService;

    @PostMapping
    public FornecedorModel criarFornecedor(@RequestBody FornecedorModel fornecedorModel){
        return fornecedorService.criarFornecedor(fornecedorModel);
    }

    @GetMapping
    public List<FornecedorModel> listarFornecedor(){
        return fornecedorService.listarFornecedor();
    }
    //ResponseEntity
    public ResponseEntity<FornecedorModel> buscarId(@PathVariable long id){
        return fornecedorService.buscarFornecedor(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarFornecedor(@PathVariable Long id){
        fornecedorService.deletarFornecedor(id);
    }


}
