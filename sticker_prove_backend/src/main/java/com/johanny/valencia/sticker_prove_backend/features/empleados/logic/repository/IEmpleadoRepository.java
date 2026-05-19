package com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;

import java.util.Optional;

public interface IEmpleadoRepository {
    EmpleadoDomain save(EmpleadoDomain empleado);
    PaginationResult<EmpleadoDomain> findByEmpresaId(Long id, Pagination pagination);
    Optional<EmpleadoDomain> findById(Long id);

    boolean existsByIdentificationNumber(String identificationNumber);
}
