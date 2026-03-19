package com.vb.exercicio.repostitories;

import com.vb.exercicio.models.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LivroRepository extends JpaRepository<LivroModel, Long> {
}
