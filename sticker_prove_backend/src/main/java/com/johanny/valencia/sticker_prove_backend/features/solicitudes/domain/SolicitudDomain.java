package com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain;

import java.time.LocalDateTime;

public class SolicitudDomain {

    private final Long id;

    private Integer areaId;
    private final LocalDateTime solicitudDate;
    private Boolean printed;
    private String requestedTime;
    private String immediateBossName;
    private final Long empresaId;
    private final Long solicitudTypeId;
    private String entryTime;
    private String exitTime;

    public SolicitudDomain(Long id, Integer areaId, LocalDateTime solicitudDate, Boolean printed, String requestedTime, String immediateBossName, Long empresaId, Long solicitudTypeId, String entryTime, String exitTime) {
        this.id = id;

        if (solicitudDate == null)
            throw new IllegalArgumentException("La fecha de solicitud es obligatoria");
        this.solicitudDate = solicitudDate;

        if (requestedTime == null || requestedTime.isBlank())
            throw new IllegalArgumentException("El tiempo solicitado es obligatorio");
        this.requestedTime = requestedTime;

        if (immediateBossName == null || immediateBossName.isBlank())
            throw new IllegalArgumentException("El nombre del jefe inmediato es obligatorio");
        this.immediateBossName = immediateBossName;

        if (empresaId == null)
            throw new IllegalArgumentException("La empresa es obligatoria");
        this.empresaId = empresaId;

        if (solicitudTypeId == null)
            throw new IllegalArgumentException("El tipo de solicitud es obligatorio");
        this.solicitudTypeId = solicitudTypeId;

        this.areaId = areaId;
        this.printed = printed;
        this.entryTime = entryTime;
        this.exitTime = exitTime;
    }

    public SolicitudDomain(Integer areaId, LocalDateTime solicitudDate, Boolean printed, String requestedTime, String immediateBossName, Long empresaId, Long solicitudTypeId, String entryTime, String exitTime) {
        this(null, areaId, solicitudDate, printed, requestedTime, immediateBossName, empresaId, solicitudTypeId, entryTime, exitTime);
    }

    public Long getId() { return id; }
    public Integer getAreaId() { return areaId; }
    public LocalDateTime getSolicitudDate() { return solicitudDate; }
    public Boolean getPrinted() { return printed; }
    public String getRequestedTime() { return requestedTime; }
    public String getImmediateBossName() { return immediateBossName; }
    public Long getEmpresaId() { return empresaId; }
    public Long getSolicitudTypeId() { return solicitudTypeId; }
    public String getEntryTime() { return entryTime; }
    public String getExitTime() { return exitTime; }
}
