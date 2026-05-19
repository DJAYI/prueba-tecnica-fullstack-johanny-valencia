package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEmpleadoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaSolicitudEmpleadoRepository extends JpaRepository<JpaSolicitudEmpleadoEntity, Integer> {
}
