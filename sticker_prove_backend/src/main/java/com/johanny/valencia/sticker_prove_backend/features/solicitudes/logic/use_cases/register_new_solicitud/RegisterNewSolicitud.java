package com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.SolicitudDomain;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud.commands.RegisterNewSolicitudCommand;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud.views.RegisterNewSolicitudView;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class RegisterNewSolicitud {

    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm");

    private final ISolicitudRepository solicitudRepository;

    public RegisterNewSolicitud(ISolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    public RegisterNewSolicitudView execute(RegisterNewSolicitudCommand command) {
        validate(command);

        LocalDateTime fechaSolicitud = LocalDateTime.of(
                command.fechaEntrada(),
                LocalTime.parse(command.horaEntrada(), TIME_FORMATTER)
        );

        long dias = ChronoUnit.DAYS.between(command.fechaEntrada(), command.fechaSalida());
        if (dias < 0) {
            throw new IllegalArgumentException("La fecha de salida debe ser posterior a la fecha de entrada");
        }
        String tiempoSolicitado = dias + " días";

        SolicitudDomain domain = new SolicitudDomain(
                null,
                fechaSolicitud,
                false,
                tiempoSolicitado,
                "N/A",
                command.empresaId(),
                command.tipoSolicitudId(),
                command.horaEntrada(),
                command.horaSalida()
        );

        SolicitudDomain saved = solicitudRepository.save(domain, command.areaIds(), command.empleadoId());
        return new RegisterNewSolicitudView(saved.getId());
    }

    private void validate(RegisterNewSolicitudCommand command) {
        if (command == null)
            throw new IllegalArgumentException("El comando no puede ser nulo");

        if (command.empresaId() == null)
            throw new IllegalArgumentException("La empresa es obligatoria");

        if (command.tipoSolicitudId() == null)
            throw new IllegalArgumentException("El tipo de solicitud es obligatorio");

        if (command.fechaEntrada() == null)
            throw new IllegalArgumentException("La fecha de entrada es obligatoria");

        if (command.fechaSalida() == null)
            throw new IllegalArgumentException("La fecha de salida es obligatoria");

        if (command.horaEntrada() == null || command.horaEntrada().isBlank())
            throw new IllegalArgumentException("La hora de entrada es obligatoria");

        if (command.horaSalida() == null || command.horaSalida().isBlank())
            throw new IllegalArgumentException("La hora de salida es obligatoria");

        if (command.empleadoId() == null)
            throw new IllegalArgumentException("El empleado es obligatorio");

        if (command.areaIds() == null || command.areaIds().isEmpty())
            throw new IllegalArgumentException("Debe incluir al menos un área en la solicitud");
    }
}
