package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaSolicitudRepository extends JpaRepository<JpaSolicitudEntity, Integer> {
}
