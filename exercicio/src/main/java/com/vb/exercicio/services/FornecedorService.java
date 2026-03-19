package com.vb.exercicio.services;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.FornecedorModel;
import com.vb.exercicio.repostitories.AutorRespository;
import com.vb.exercicio.repostitories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    public FornecedorModel criarFornecedor(FornecedorModel fornecedorModel){
        return fornecedorRepository.save(fornecedorModel);
    }

    public List<FornecedorModel> listarFornecedor(){
        return fornecedorRepository.findAll();
    }

    public Optional<FornecedorModel> buscarFornecedor(Long id){
        return fornecedorRepository.findById(id);
    }

    public void deletarFornecedor(Long id){
        fornecedorRepository.deleteById(id);
    }


}
