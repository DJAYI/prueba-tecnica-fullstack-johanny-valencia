package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaTipoSolicitudEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaTipoSolicitudRepository extends JpaRepository<JpaTipoSolicitudEntity, Integer> {
}
