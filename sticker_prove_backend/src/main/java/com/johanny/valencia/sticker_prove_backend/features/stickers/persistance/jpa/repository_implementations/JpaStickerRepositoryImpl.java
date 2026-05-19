package com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.JpaEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.repository_implementations.IJpaEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations.IJpaSolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.domain.StickerDomain;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.repository.IStickerRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.Sticker;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaStickerRepositoryImpl implements IStickerRepository {

    private final IJpaStickerRepository stickerRepository;
    private final IJpaEmpleadoRepository empleadoRepository;
    private final IJpaSolicitudRepository solicitudRepository;

    public JpaStickerRepositoryImpl(
            IJpaStickerRepository stickerRepository,
            IJpaEmpleadoRepository empleadoRepository,
            IJpaSolicitudRepository solicitudRepository
    ) {
        this.stickerRepository = stickerRepository;
        this.empleadoRepository = empleadoRepository;
        this.solicitudRepository = solicitudRepository;
    }

    @Override
    public StickerDomain save(StickerDomain domain, Long solicitudId) {
        JpaEmpleadoEntity empleado = empleadoRepository.findById(domain.getEmpleadoId().intValue())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + domain.getEmpleadoId()));

        JpaSolicitudEntity solicitud = solicitudRepository.findById(solicitudId.intValue())
                .orElseThrow(() -> new RuntimeException("Solicitud no encontrada con ID: " + solicitudId));

        Sticker entity = new Sticker();
        entity.setFechaEntrada(domain.getEntryDate());
        entity.setFechaSalida(domain.getExitDate());
        entity.setHoraEntrada(domain.getEntryTime());
        entity.setHoraSalida(domain.getExitTime());
        entity.setIdenEmpleado(empleado);
        entity.setIdenSolicitud(solicitud);
        entity.setEsTemporal(domain.getIsTemporary());
        entity.setDevolvioStickers(domain.getReturnedStickers());
        entity.setFechaDevolucion(domain.getReturnDate());

        Sticker saved = stickerRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<StickerDomain> findById(Long id) {
        return stickerRepository.findById(id.intValue()).map(this::toDomain);
    }

    @Override
    public PaginationResult<StickerDomain> findAll(Pagination pagination) {
        Pageable pageable = PageRequest.of(pagination.page(), pagination.size());
        var result = stickerRepository.findAll(pageable);

        return new PaginationResult<>(
                result.getContent().stream().map(this::toDomain).toList(),
                (int) result.getTotalElements(),
                pagination.page(),
                pagination.size()
        );
    }

    @Override
    public PaginationResult<StickerDomain> findByEmpleadoId(Long empleadoId, Pagination pagination) {
        Pageable pageable = PageRequest.of(pagination.page(), pagination.size());
        var result = stickerRepository.findByIdenEmpleado_Id(empleadoId.intValue(), pageable);

        return new PaginationResult<>(
                result.getContent().stream().map(this::toDomain).toList(),
                (int) result.getTotalElements(),
                pagination.page(),
                pagination.size()
        );
    }

    private StickerDomain toDomain(Sticker entity) {
        return new StickerDomain(
                entity.getId().longValue(),
                entity.getFechaEntrada(),
                entity.getFechaSalida(),
                entity.getHoraEntrada(),
                entity.getHoraSalida(),
                entity.getIdenEmpleado().getId().longValue(),
                entity.getIdenSolicitud() != null ? entity.getIdenSolicitud().getId().longValue() : null,
                entity.getEsTemporal(),
                entity.getDevolvioStickers(),
                entity.getFechaDevolucion()
        );
    }
}
