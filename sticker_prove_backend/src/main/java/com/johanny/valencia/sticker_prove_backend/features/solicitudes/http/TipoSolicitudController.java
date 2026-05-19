package com.johanny.valencia.sticker_prove_backend.features.solicitudes.http;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipo_solicitud_by_id.QueryTipoSolicitudById;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipo_solicitud_by_id.views.QueryTipoSolicitudByIdView;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipos_solicitud_listed.QueryTiposSolicitudListed;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipos_solicitud_listed.views.QueryTiposSolicitudListedView;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/tipos-solicitud")
public class TipoSolicitudController {
    private final QueryTiposSolicitudListed queryTiposSolicitudListed;
    private final QueryTipoSolicitudById queryTipoSolicitudById;

    public TipoSolicitudController(QueryTiposSolicitudListed queryTiposSolicitudListed, QueryTipoSolicitudById queryTipoSolicitudById) {
        this.queryTiposSolicitudListed = queryTiposSolicitudListed;
        this.queryTipoSolicitudById = queryTipoSolicitudById;
    }

    @GetMapping
    ResponseEntity<QueryTiposSolicitudListedView> retieveTiposSolicitud() {
        return ResponseEntity.ok(queryTiposSolicitudListed.execute());
    }

    @GetMapping("/{id}")
    ResponseEntity<QueryTipoSolicitudByIdView> retrieveTipoSolicitudById(@PathVariable Long id){
        return ResponseEntity.ok(queryTipoSolicitudById.execute(id));
    }
}
