package com.johanny.valencia.sticker_prove_backend.features.empresas.domain;

public class EmpresaDomain {
    private final Long id;
    private final String socialReason;
    private final String nit;
    private String address;
    private String phoneNumber;

    public EmpresaDomain(Long id, String socialReason, String nit, String address, String phoneNumber) {
        this.id = id;

        if (socialReason == null || socialReason.isBlank()) throw new IllegalArgumentException("Razón social está vacía");
        this.socialReason = socialReason;

        if (nit == null || nit.isBlank()) throw new IllegalArgumentException("NIT está vacía");
        this.nit = nit;

        this.address = address;
        this.phoneNumber = phoneNumber;
    }

    public EmpresaDomain(String socialReason, String nit, String address, String phoneNumber) {
        this(null, socialReason, nit, address, phoneNumber);
    }

    public Long getId() {
        return id;
    }

    public String getSocialReason() {
        return socialReason;
    }

    public String getNit() {
        return nit;
    }

    public String getAddress() {
        return address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
