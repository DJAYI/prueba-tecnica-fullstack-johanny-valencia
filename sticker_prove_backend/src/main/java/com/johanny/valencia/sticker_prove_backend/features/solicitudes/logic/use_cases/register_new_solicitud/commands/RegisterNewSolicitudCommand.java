package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud.commands;

import java.time.LocalDate;
import java.util.List;

public record RegisterNewSolicitudCommand(
        Long empresaId,
        List<Long> areaIds,
        LocalDate fechaEntrada,
        LocalDate fechaSalida,
        String horaEntrada,
        String horaSalida,
        Long tipoSolicitudId,
        Long empleadoId,
        Boolean isTemporal
) {}
