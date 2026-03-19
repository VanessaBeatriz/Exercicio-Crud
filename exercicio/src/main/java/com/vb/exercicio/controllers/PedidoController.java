package com.vb.exercicio.controllers;

import com.vb.exercicio.models.PedidoModel;
import com.vb.exercicio.services.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping(name = "/pedido")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public PedidoModel criarPedido(@RequestBody PedidoModel pedidoModel){
        return pedidoService.criarPedido(pedidoModel);
    }

    @GetMapping
    public List<PedidoModel> listarPedido(){
        return pedidoService.listarPedido();
    }

    @GetMapping
    public ResponseEntity<PedidoModel> buscarProduto(@PathVariable Long id){
        return pedidoService.buscarPedido(id)
                .map(ResponseEntity::ok) //retirna 200 ok
                .orElse(ResponseEntity.notFound().build()); // retorna 404 Not Found
    }

    public void deletarPedido(@PathVariable Long id){
        pedidoService.deletarPedido(id);
    }

}
