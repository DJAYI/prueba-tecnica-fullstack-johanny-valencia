package com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.register_new_sticker;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.SolicitudDomain;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.domain.StickerDomain;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.repository.IStickerRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.register_new_sticker.commands.RegisterNewStickerCommand;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.register_new_sticker.views.RegisterNewStickerView;

import java.time.LocalDate;

public class RegisterNewSticker {

    private final ISolicitudRepository solicitudRepository;
    private final IStickerRepository stickerRepository;

    public RegisterNewSticker(ISolicitudRepository solicitudRepository, IStickerRepository stickerRepository) {
        this.solicitudRepository = solicitudRepository;
        this.stickerRepository = stickerRepository;
    }

    public RegisterNewStickerView execute(RegisterNewStickerCommand command) {
        SolicitudDomain solicitud = solicitudRepository.findById(command.solicitudId())
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con ID: " + command.solicitudId()));

        Long empleadoId = solicitudRepository.findEmpleadoIdBySolicitudId(command.solicitudId());

        LocalDate fechaEntrada = solicitud.getSolicitudDate().toLocalDate();
        int dias = parseDias(solicitud.getRequestedTime());
        LocalDate fechaSalida = fechaEntrada.plusDays(dias);

        StickerDomain stickerDomain = new StickerDomain(
                fechaEntrada,
                fechaSalida,
                solicitud.getEntryTime(),
                solicitud.getExitTime(),
                empleadoId,
                command.isTemporal()
        );

        StickerDomain saved = stickerRepository.save(stickerDomain, command.solicitudId());
        return new RegisterNewStickerView(command.solicitudId(), saved.getId());
    }

    private int parseDias(String tiempoSolicitado) {
        try {
            String numero = tiempoSolicitado.replaceAll("[^0-9]", "");
            return Integer.parseInt(numero);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
