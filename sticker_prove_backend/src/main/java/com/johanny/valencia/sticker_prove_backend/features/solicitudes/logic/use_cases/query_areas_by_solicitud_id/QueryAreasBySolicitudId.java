package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_areas_by_solicitud_id;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_areas_by_solicitud_id.views.QueryAreasBySolicitudIdView;

public class QueryAreasBySolicitudId {

    private final ISolicitudRepository solicitudRepository;

    public QueryAreasBySolicitudId(ISolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    public QueryAreasBySolicitudIdView execute(Long solicitudId) {
        if (solicitudId == null || solicitudId <= 0)
            throw new IllegalArgumentException("ID de solicitud inválido");

        return new QueryAreasBySolicitudIdView(
                solicitudRepository.findAreaNamesBySolicitudId(solicitudId)
        );
    }
}
