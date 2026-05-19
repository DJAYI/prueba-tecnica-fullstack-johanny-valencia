package com.johanny.valencia.sticker_prove_backend.features.areas.domain;

import org.jspecify.annotations.NonNull;

import java.util.Locale;

public class AreaDomain {
    private final Long id;
    private String name;
    private String carnetCode;

    public AreaDomain(Long id, String name, String carnetCode) {
        this.id = id;

        if (name == null || name.isBlank()) throw new IllegalArgumentException("El nombre del área es obligatorio");
        this.name = name;

        if (carnetCode == null || name.isBlank()) throw new IllegalArgumentException("El código de carnet del área es obligatorio");
        this.carnetCode = getCarnetCode(carnetCode);
    }

    private static @NonNull String getCarnetCode(String carnetCode) {
        return carnetCode.substring(0, 1).toUpperCase(Locale.ROOT) + carnetCode.substring(1);
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCarnetCode() {
        return carnetCode;
    }
}
