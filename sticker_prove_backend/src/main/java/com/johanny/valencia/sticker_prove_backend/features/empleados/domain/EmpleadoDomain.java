package com.johanny.valencia.sticker_prove_backend.features.empleados.domain;

import java.time.LocalDate;

public class EmpleadoDomain {

    private final Long id;

    private String firstname;
    private String lastname;

    private final String identificationNumber;
    private String identificatonType;

    private String phoneNumber;
    private String bloodType;
    private LocalDate birthDate;

    private String imageUrl;

    private final Long empresaId;

    public EmpleadoDomain(Long id, String identificationNumber, Long empresaId, String imageUrl, LocalDate birthDate, String bloodType, String phoneNumber, String identificatonType, String lastname, String firstname) {
        this.id = id;

        if (identificationNumber == null || identificationNumber.isBlank())
            throw new IllegalArgumentException("Número de Identificación no puede ser nulo");
        this.identificationNumber = identificationNumber;

        if (empresaId == null)
            throw new IllegalArgumentException("El empleado debe pertenecer a una empresa");
        this.empresaId = empresaId;

        this.imageUrl = imageUrl;

        if (birthDate == null || birthDate.isAfter(LocalDate.now()))
            throw new IllegalArgumentException("La fecha de nacimiento es invalida");
        this.birthDate = birthDate;

        if (bloodType == null || bloodType.isBlank())
            throw new IllegalArgumentException("Tipo de Sangre es requerido");
        this.bloodType = bloodType;


        this.phoneNumber = phoneNumber;

        if (identificatonType == null || identificatonType.isBlank())
            throw new IllegalArgumentException("El tipo de documento de identificación es requerido");
        this.identificatonType = identificatonType;

        if (lastname == null || lastname.isBlank())
            throw new IllegalArgumentException("El apellido del empleado es requerido");
        this.lastname = lastname;

        if (firstname == null || firstname.isBlank())
            throw new IllegalArgumentException("El nombre del empleado es requerido");
        this.firstname = firstname;
    }

    public EmpleadoDomain(String identificationNumber, Long empresaId, String imageUrl, LocalDate birthDate, String bloodType, String phoneNumber, String identificatonType, String lastname, String firstname) {

        this(null, identificationNumber, empresaId, imageUrl, birthDate, bloodType, phoneNumber, identificatonType, lastname, firstname);
    }

    public Long getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getIdentificationNumber() {
        return identificationNumber;
    }

    public String getIdentificatonType() {
        return identificatonType;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getBloodType() {
        return bloodType;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public Long getEmpresaId() {
        return empresaId;
    }

    public String getFullname() {
        return firstname.concat(" " + lastname).toUpperCase();
    }
}
