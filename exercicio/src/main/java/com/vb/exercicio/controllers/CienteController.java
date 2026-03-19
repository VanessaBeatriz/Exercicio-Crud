package com.vb.exercicio.controllers;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.ClienteModel;
import com.vb.exercicio.services.AutorService;
import com.vb.exercicio.services.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/cliente")
public class CienteController {


    @Autowired
    private ClienteService clienteService;

    @PostMapping
    public ClienteModel criarCliente(@RequestBody ClienteModel clienteModel){
        return clienteService.criarCliente(clienteModel);
    }

    @GetMapping
    public List<ClienteModel> listarCliente(){
        return clienteService.listarCliente();
    }
    //ResponseEntity
    public ResponseEntity<ClienteModel> buscarCliente(@PathVariable long id){
        return clienteService.buscarCliente(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    public void deletarCliente(@PathVariable Long id){
        clienteService.deletarCLiente(id);
    }


}
