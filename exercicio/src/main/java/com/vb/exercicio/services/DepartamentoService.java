package com.vb.exercicio.services;

import com.vb.exercicio.models.AutorModel;
import com.vb.exercicio.models.DepartamentoModel;
import com.vb.exercicio.repostitories.AutorRespository;
import com.vb.exercicio.repostitories.DepartamentoRespository;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

public class DepartamentoService {


    @Autowired
    private DepartamentoRespository departamentoRespository;

    public DepartamentoModel criarDepartamento(DepartamentoModel departamentoModel){
        return departamentoRespository.save(departamentoModel);
    }

    public List<DepartamentoModel> listarDepartamento(){
        return departamentoRespository.findAll();
    }

    public Optional<DepartamentoModel> buscarDepartamento(Long id){
        return departamentoRespository.findById(id);
    }

    public void deletarDepartamento(Long id){
        departamentoRespository.deleteById(id);
    }


}
