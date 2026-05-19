package com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_area_by_id;

import com.johanny.valencia.sticker_prove_backend.features.areas.logic.repository.IAreaRepository;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_area_by_id.views.QueryAreaByIdView;

public class QueryAreaById {
    private final IAreaRepository repository;

    public QueryAreaById(IAreaRepository repository) {
        this.repository = repository;
    }

    public QueryAreaByIdView execute(Long id) {
        if (id == null) throw new RuntimeException("ID del área no puede ser nulo");
        if (id < 0) throw new RuntimeException("ID del área no puede ser negativo");

        return this.repository.findById(id).map(
                e -> new QueryAreaByIdView(e.getId(), e.getName(), e.getCarnetCode())
        ).orElseThrow(()-> new RuntimeException("Área con id " + id + " no encontrada"));
    }
}
