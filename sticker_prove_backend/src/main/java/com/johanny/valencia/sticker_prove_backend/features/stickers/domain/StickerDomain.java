package com.johanny.valencia.sticker_prove_backend.features.stickers.domain;

import java.time.LocalDate;

public class StickerDomain {

    private final Long id;

    private LocalDate entryDate;
    private LocalDate exitDate;
    private String entryTime;
    private String exitTime;
    private final Long empleadoId;
    private Long solicitudId;
    private Boolean isTemporary;
    private Boolean returnedStickers;
    private LocalDate returnDate;

    public StickerDomain(Long id, LocalDate entryDate, LocalDate exitDate, String entryTime, String exitTime, Long empleadoId, Long solicitudId, Boolean isTemporary, Boolean returnedStickers, LocalDate returnDate) {
        this.id = id;

        if (entryDate == null)
            throw new IllegalArgumentException("La fecha de entrada es obligatoria");
        this.entryDate = entryDate;

        if (exitDate == null)
            throw new IllegalArgumentException("La fecha de salida es obligatoria");
        this.exitDate = exitDate;

        if (entryTime == null || entryTime.isBlank())
            throw new IllegalArgumentException("La hora de entrada es obligatoria");
        this.entryTime = entryTime;

        if (exitTime == null || exitTime.isBlank())
            throw new IllegalArgumentException("La hora de salida es obligatoria");
        this.exitTime = exitTime;

        if (empleadoId == null)
            throw new IllegalArgumentException("El empleado es obligatorio");
        this.empleadoId = empleadoId;

        this.solicitudId = solicitudId;
        this.isTemporary = isTemporary;
        this.returnedStickers = returnedStickers;
        this.returnDate = returnDate;
    }

    public StickerDomain(LocalDate entryDate, LocalDate exitDate, String entryTime, String exitTime, Long empleadoId, Boolean isTemporary) {
        this(null, entryDate, exitDate, entryTime, exitTime, empleadoId, null, isTemporary, null, null);
    }

    public Long getId() { return id; }
    public LocalDate getEntryDate() { return entryDate; }
    public LocalDate getExitDate() { return exitDate; }
    public String getEntryTime() { return entryTime; }
    public String getExitTime() { return exitTime; }
    public Long getEmpleadoId() { return empleadoId; }
    public Long getSolicitudId() { return solicitudId; }
    public Boolean getIsTemporary() { return isTemporary; }
    public Boolean getReturnedStickers() { return returnedStickers; }
    public LocalDate getReturnDate() { return returnDate; }
}
