package com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.JpaEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.JpaEmpresaEntity;
import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.repository_implementations.IJpaEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public class JpaEmpleadoRepositoryImpl implements IEmpleadoRepository {
    private final IJpaEmpleadoRepository empleadoRepository;
    private final IJpaEmpresaRepository empresaRepository;

    public JpaEmpleadoRepositoryImpl(IJpaEmpleadoRepository empleadoRepository, IJpaEmpresaRepository empresaRepository) {
        this.empleadoRepository = empleadoRepository;
        this.empresaRepository = empresaRepository;
    }

    @Override
    public EmpleadoDomain save(EmpleadoDomain empleado) {

        JpaEmpresaEntity empresaEncontrada = empresaRepository.findById(empleado.getEmpresaId().intValue())
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada"));

        var saved = empleadoRepository.save(
                JpaEmpleadoEntity.builder()
                        .nombres(empleado.getFirstname())
                        .apellidos(empleado.getLastname())
                        .fechaNacimiento(empleado.getBirthDate())
                        .urlImagen(empleado.getImageUrl())
                        .idenEmpresa(empresaEncontrada.getId())
                        .nombreCompleto(empleado.getFullname())
                        .telefono(parsePhoneNumber(empleado.getPhoneNumber()))
                        .tipoSangre(empleado.getBloodType())
                        .tipoIdentificacion(empleado.getIdentificatonType())
                        .numeroIdentificacion(parseIdentificationNumber(empleado.getIdentificationNumber())
                        ).build());

        return toDomain(saved);
    }

    @Override
    public PaginationResult<EmpleadoDomain> findByEmpresaId(Long id, Pagination pagination) {
        if (!empresaRepository.existsById(id.intValue())) {
            throw new RuntimeException("Empresa no encontrada");
        }

        Pageable pageable = PageRequest.of(
                pagination.page(),
                pagination.size()
        );

        var result = empleadoRepository.findJpaEmpleadoEntitiesByIdenEmpresa(id.intValue(), pageable);

        return new PaginationResult<EmpleadoDomain>(
                result.getContent()
                        .stream()
                        .map(this::toDomain)
                        .toList(),
                (int) result.getTotalElements(),
                pagination.page(),
                pagination.size()
        );
    }

    @Override
    public Optional<EmpleadoDomain> findById(Long id) {
        return empleadoRepository.findById(id.intValue()).map(this::toDomain);
    }

    @Override
    public boolean existsByIdentificationNumber(String identificationNumber) {
        return empleadoRepository.existsByNumeroIdentificacion(
                parseIdentificationNumber(identificationNumber)
        );
    }

    private BigDecimal parsePhoneNumber(String phoneNumber) {

        if (phoneNumber == null || phoneNumber.isBlank()) {
            return null;
        }

        String normalized = phoneNumber
                .replaceAll("[^0-9]", "");

        if (normalized.isBlank()) {
            throw new IllegalArgumentException("Número telefónico inválido");
        }

        try {
            return new BigDecimal(normalized);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Número telefónico fuera de rango: " + phoneNumber
            );
        }
    }

    private Long parseIdentificationNumber(String identificationNumber) {

        if (identificationNumber == null || identificationNumber.isBlank()) {
            throw new IllegalArgumentException(
                    "Número de identificación requerido"
            );
        }

        String normalized = identificationNumber
                .replaceAll("[^0-9]", "");

        if (normalized.isBlank()) {
            throw new IllegalArgumentException(
                    "Número de identificación inválido"
            );
        }

        try {
            return Long.parseLong(normalized);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Número de identificación fuera de rango"
            );
        }
    }

    private String formatPhoneNumber(BigDecimal phone) {

        if (phone == null) {
            return null;
        }

        return phone.toPlainString();
    }

    private String formatIdentificationNumber(Long identificationNumber) {

        if (identificationNumber == null) {
            return null;
        }

        return identificationNumber.toString();
    }


    private EmpleadoDomain toDomain(JpaEmpleadoEntity entity) {
        return new EmpleadoDomain(
                entity.getId().longValue(),
                formatIdentificationNumber(entity.getNumeroIdentificacion()),
                entity.getIdenEmpresa().longValue(),
                entity.getUrlImagen(),
                entity.getFechaNacimiento(),
                entity.getTipoSangre(),
                formatPhoneNumber(entity.getTelefono()),
                entity.getTipoIdentificacion(),
                entity.getApellidos(),
                entity.getNombres()
        );
    }
}
