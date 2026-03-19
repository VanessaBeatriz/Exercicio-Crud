package com.vb.exercicio.repostitories;

import com.vb.exercicio.models.AutorModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRespository extends JpaRepository<AutorModel, Long> {
}
