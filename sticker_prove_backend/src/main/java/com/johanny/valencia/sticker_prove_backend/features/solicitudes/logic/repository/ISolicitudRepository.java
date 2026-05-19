package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.SolicitudDomain;

import java.util.List;
import java.util.Optional;

public interface ISolicitudRepository {
    SolicitudDomain save(SolicitudDomain solicitudDomain, List<Long> areaIds, Long empleadoId);

    Optional<SolicitudDomain> findById(Long id);

    Long findEmpleadoIdBySolicitudId(Long solicitudId);

    List<String> findAreaNamesBySolicitudId(Long solicitudId);
}
