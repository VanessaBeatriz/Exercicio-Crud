package com.vb.exercicio.services;

import com.vb.exercicio.models.PedidoModel;
import com.vb.exercicio.repostitories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public PedidoModel criarPedido(PedidoModel pedidoModel){
        return pedidoRepository.save(pedidoModel);
    }

    public List<PedidoModel> listarPedido(){
        return pedidoRepository.findAll();
    }

    public Optional<PedidoModel> buscarPedido(Long id){
        return pedidoRepository.findById(id);
    }

    public void deletarPedido(Long id){
        pedidoRepository.deleteById(id);
    }

}
