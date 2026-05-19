package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipo_solicitud_by_id;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ITipoSolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipo_solicitud_by_id.views.QueryTipoSolicitudByIdView;

public class QueryTipoSolicitudById {
    private final ITipoSolicitudRepository repository;

    public QueryTipoSolicitudById(ITipoSolicitudRepository repository) {
        this.repository = repository;
    }

    public QueryTipoSolicitudByIdView execute(Long id){
        if (id == null) throw new RuntimeException("ID de tipo de solicitud no puede ser nulo");
        if (id < 0) throw new RuntimeException("ID de tipo de solicitud no puede ser negativo");

        return this.repository.findById(id).
                map((i) -> new QueryTipoSolicitudByIdView(i.getId(), i.getName(), i.getCode()))
                .orElseThrow(() -> new RuntimeException("Tipo de solicitud no encontrado"));
    }
}
