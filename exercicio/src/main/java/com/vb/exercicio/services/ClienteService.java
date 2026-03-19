package com.vb.exercicio.services;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.ClienteModel;
import com.vb.exercicio.repostitories.AutorRespository;
import com.vb.exercicio.repostitories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public ClienteModel criarCliente(ClienteModel clienteModel){
        return clienteRepository.save(clienteModel);
    }

    public List<ClienteModel> listarCliente(){
        return clienteRepository.findAll();
    }

    public Optional<ClienteModel> buscarCliente(Long id){
        return clienteRepository.findById(id);
    }

    public void deletarCLiente(Long id){
        clienteRepository.deleteById(id);
    }

}
