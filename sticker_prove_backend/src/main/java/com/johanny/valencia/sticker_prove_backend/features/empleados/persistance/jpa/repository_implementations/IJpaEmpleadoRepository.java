package com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.JpaEmpleadoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaEmpleadoRepository extends JpaRepository<JpaEmpleadoEntity, Integer> {
    Page<JpaEmpleadoEntity> findJpaEmpleadoEntitiesByIdenEmpresa(Integer idenEmpresa, Pageable pageable);

    boolean existsByNumeroIdentificacion(Long numeroIdentificacion);
}
