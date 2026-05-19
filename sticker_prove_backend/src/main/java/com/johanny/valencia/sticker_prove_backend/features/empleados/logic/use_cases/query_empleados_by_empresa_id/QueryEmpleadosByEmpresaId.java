package com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.query_empleados_by_empresa_id;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;

public class QueryEmpleadosByEmpresaId {
    private final IEmpleadoRepository repository;

    public QueryEmpleadosByEmpresaId(IEmpleadoRepository repository) {
        this.repository = repository;
    }

    public PaginationResult<EmpleadoDomain> execute(Long empresaId, Pagination pagination) {
        if (empresaId == null) throw new RuntimeException("ID de la empresa no puede ser nulo");
        if (empresaId < 0) throw new RuntimeException("ID de la empresa no puede ser negativo");

        return repository.findByEmpresaId(empresaId, pagination);
    }
}
