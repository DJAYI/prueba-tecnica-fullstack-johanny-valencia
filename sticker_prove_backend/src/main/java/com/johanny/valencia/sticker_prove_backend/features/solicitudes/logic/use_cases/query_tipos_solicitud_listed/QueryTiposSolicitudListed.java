package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipos_solicitud_listed;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ITipoSolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipos_solicitud_listed.views.QueryTiposSolicitudListedView;

public class QueryTiposSolicitudListed {
    private final ITipoSolicitudRepository tipoSolicitudRepository;

    public QueryTiposSolicitudListed(ITipoSolicitudRepository tipoSolicitudRepository) {
        this.tipoSolicitudRepository = tipoSolicitudRepository;
    }

    public QueryTiposSolicitudListedView execute(){
        return new QueryTiposSolicitudListedView(tipoSolicitudRepository.findAll());
    }
}
