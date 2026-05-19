package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.TipoSolicitudDomain;

import java.util.List;
import java.util.Optional;

public interface ITipoSolicitudRepository {
    List<TipoSolicitudDomain> findAll();
    Optional<TipoSolicitudDomain> findById(Long id);
}
