package com.johanny.valencia.sticker_prove_backend.features.stickers.views;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public record StickerDetailsView(
        Long id,
        LocalDate entryDate,
        LocalDate exitDate,
        String entryTime,
        String exitTime,
        EmpleadoResumen empleado,
        SolicitudResumen solicitud,
        Boolean isTemporary,
        Boolean returnedStickers,
        LocalDate returnDate
) {
    public record EmpleadoResumen(
            String firstname,
            String lastname,
            String identificationNumber,
            String imageUrl
    ) {}

    public record SolicitudResumen(
            LocalDateTime requestDate,
            String timeRequested,
            Long requestTypeId,
            List<String> areas,
            String horaEntrada,
            String horaSalida,
            String empresaName
    ) {}
}
