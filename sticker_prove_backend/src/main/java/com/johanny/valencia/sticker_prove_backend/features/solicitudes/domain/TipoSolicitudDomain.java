package com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain;

public class TipoSolicitudDomain {
    private final Long id;
    private final String code;
    private String name;

    public TipoSolicitudDomain(Long id, String code, String name) {
        this.id = id;

        if (code == null || code.isBlank()) throw new IllegalArgumentException("Codigo del área no puede ser nulo");
        this.code = code;

        if (name == null || name.isBlank()) throw new IllegalArgumentException("Nombre del área no puede ser nulo");
        this.name = name;
    }

    public TipoSolicitudDomain(String code, String name) {
        this(null, code, name);
    }

    public Long getId() {
        return id;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }
}
