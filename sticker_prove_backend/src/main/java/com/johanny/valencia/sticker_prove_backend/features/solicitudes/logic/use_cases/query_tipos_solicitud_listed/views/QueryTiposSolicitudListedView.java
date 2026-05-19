package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipos_solicitud_listed.views;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.TipoSolicitudDomain;

import java.util.List;

public record QueryTiposSolicitudListedView(List<TipoSolicitudDomain> list) {
}
