package com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.query_empleado_by_id;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;

public class QueryEmpleadoById {
    private final IEmpleadoRepository repository;

    public QueryEmpleadoById(IEmpleadoRepository repository) {
        this.repository = repository;
    }

    public EmpleadoDomain execute(Long id){
        if (id == null || id <= 0) throw new IllegalArgumentException("ID inválido para búsqueda");

        return this.repository.findById(id).map(
                e -> new EmpleadoDomain(
                        e.getId(),
                        e.getIdentificationNumber(),
                        e.getEmpresaId(),
                        e.getImageUrl(),
                        e.getBirthDate(),
                        e.getBloodType(),
                        e.getPhoneNumber(),
                        e.getIdentificatonType(),
                        e.getLastname(),
                        e.getFirstname()
                )).orElseThrow(() ->
                new RuntimeException(
                        "Empleado no encontrado con ID: " + id
                )
        );


    }
}
