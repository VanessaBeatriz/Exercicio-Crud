package com.vb.exercicio.repostitories;

import com.vb.exercicio.models.DepartamentoModel;
import org.hibernate.type.descriptor.converter.spi.JpaAttributeConverter;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartamentoRespository extends JpaRepository<DepartamentoModel, Long> {
}
