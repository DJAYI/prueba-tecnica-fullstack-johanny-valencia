package com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado.commands;

import java.time.LocalDate;

public record RegisterNewEmpleadoCommand(String identificationNumber, Long empresaId, String imageUrl, LocalDate birthDate, String bloodType, String phoneNumber, String identificatonType, String lastname, String firstname) {
}
