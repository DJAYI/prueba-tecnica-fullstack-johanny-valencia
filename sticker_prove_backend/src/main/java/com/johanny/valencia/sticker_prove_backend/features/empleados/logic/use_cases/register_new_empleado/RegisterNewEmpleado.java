package com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado.commands.RegisterNewEmpleadoCommand;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado.views.RegisterNewEmpleadoView;

import java.time.LocalDate;

public class RegisterNewEmpleado {
    private final IEmpleadoRepository repository;

    public RegisterNewEmpleado(IEmpleadoRepository repository) {
        this.repository = repository;
    }

    public RegisterNewEmpleadoView execute(RegisterNewEmpleadoCommand command) {

        validate(command);

        if (repository.existsByIdentificationNumber(command.identificationNumber())) {
            throw new IllegalArgumentException("Ya existe un empleado con ese documento");
        }

        var newEmpleado = this.repository.save(new EmpleadoDomain(
                command.identificationNumber(),
                command.empresaId(),
                command.imageUrl(),
                command.birthDate(),
                command.bloodType(),
                command.phoneNumber(),
                command.identificatonType(),
                command.lastname(),
                command.firstname()
        ));

        return new RegisterNewEmpleadoView(newEmpleado.getId(), newEmpleado.getEmpresaId());
    }

    private void validate(RegisterNewEmpleadoCommand command) {

        if (command == null) {
            throw new IllegalArgumentException("El comando no puede ser nulo");
        }

        if (command.identificationNumber() == null || command.identificationNumber().isBlank()) {
            throw new IllegalArgumentException("El número de identificación es obligatorio");
        }

        if (command.empresaId() == null) {
            throw new IllegalArgumentException("La empresa es obligatoria");
        }

        if (command.firstname() == null || command.firstname().isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }

        if (command.lastname() == null || command.lastname().isBlank()) {
            throw new IllegalArgumentException("El apellido es obligatorio");
        }

        if (command.birthDate() == null) {
            throw new IllegalArgumentException("La fecha de nacimiento es obligatoria");
        }

        if (command.birthDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de nacimiento no puede ser futura");
        }
    }
}
