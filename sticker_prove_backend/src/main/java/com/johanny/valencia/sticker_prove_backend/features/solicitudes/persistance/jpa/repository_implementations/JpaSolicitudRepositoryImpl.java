package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.JpaAreaEntity;
import com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.repository_implementations.IJpaAreaRepository;
import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.JpaEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.repository_implementations.IJpaEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.JpaEmpresaEntity;
import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.repository_implementations.IJpaEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.SolicitudDomain;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudesAreaEntity;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaSolicitudRepositoryImpl implements ISolicitudRepository {

    private final IJpaSolicitudRepository solicitudRepository;
    private final IJpaEmpresaRepository empresaRepository;
    private final IJpaTipoSolicitudRepository tipoSolicitudRepository;
    private final IJpaAreaRepository areaRepository;
    private final IJpaEmpleadoRepository empleadoRepository;
    private final IJpaSolicitudesAreaRepository solicitudesAreaRepository;
    private final IJpaSolicitudEmpleadoRepository solicitudEmpleadoRepository;

    public JpaSolicitudRepositoryImpl(
            IJpaSolicitudRepository solicitudRepository,
            IJpaEmpresaRepository empresaRepository,
            IJpaTipoSolicitudRepository tipoSolicitudRepository,
            IJpaAreaRepository areaRepository,
            IJpaEmpleadoRepository empleadoRepository,
            IJpaSolicitudesAreaRepository solicitudesAreaRepository,
            IJpaSolicitudEmpleadoRepository solicitudEmpleadoRepository
    ) {
        this.solicitudRepository = solicitudRepository;
        this.empresaRepository = empresaRepository;
        this.tipoSolicitudRepository = tipoSolicitudRepository;
        this.areaRepository = areaRepository;
        this.empleadoRepository = empleadoRepository;
        this.solicitudesAreaRepository = solicitudesAreaRepository;
        this.solicitudEmpleadoRepository = solicitudEmpleadoRepository;
    }

    @Override
    public SolicitudDomain save(SolicitudDomain solicitudDomain, List<Long> areaIds, Long empleadoId) {
        JpaEmpresaEntity empresa = empresaRepository.findById(solicitudDomain.getEmpresaId().intValue())
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada con ID: " + solicitudDomain.getEmpresaId()));

        var tipoSolicitud = tipoSolicitudRepository.findById(solicitudDomain.getSolicitudTypeId().intValue())
                .orElseThrow(() -> new RuntimeException("Tipo de solicitud no encontrado con ID: " + solicitudDomain.getSolicitudTypeId()));

        JpaSolicitudEntity entity = new JpaSolicitudEntity();
        entity.setIdenArea(solicitudDomain.getAreaId());
        entity.setFechaSolicitud(solicitudDomain.getSolicitudDate());
        entity.setImprimioSolicitud(solicitudDomain.getPrinted() != null ? (solicitudDomain.getPrinted() ? "SI" : "NO") : "NO");
        entity.setTiempoSolicitado(solicitudDomain.getRequestedTime());
        entity.setNombreJefeInmediato(solicitudDomain.getImmediateBossName());
        entity.setIdenEmpresa(empresa);
        entity.setHoraEntrada(solicitudDomain.getEntryTime());
        entity.setHoraSalida(solicitudDomain.getExitTime());
        entity.setIdenTiposolicitud(tipoSolicitud);

        JpaSolicitudEntity savedSolicitud = solicitudRepository.saveAndFlush(entity);

        for (Long areaId : areaIds) {
            JpaAreaEntity area = areaRepository.findById(areaId.intValue())
                    .orElseThrow(() -> new RuntimeException("Área no encontrada con ID: " + areaId));
            JpaSolicitudesAreaEntity solicitudesArea = new JpaSolicitudesAreaEntity();
            solicitudesArea.setSolicitudIden(savedSolicitud);
            solicitudesArea.setAreaIden(area);
            solicitudesAreaRepository.save(solicitudesArea);
        }

        JpaEmpleadoEntity empleado = empleadoRepository.findById(empleadoId.intValue())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con ID: " + empleadoId));
        JpaSolicitudEmpleadoEntity solicitudEmpleado = new JpaSolicitudEmpleadoEntity();
        solicitudEmpleado.setSolicitudIden(savedSolicitud);
        solicitudEmpleado.setEmpleadoIden(empleado);
        solicitudEmpleadoRepository.save(solicitudEmpleado);

        return toDomain(savedSolicitud);
    }

    @Override
    public Optional<SolicitudDomain> findById(Long id) {
        return solicitudRepository.findById(id.intValue()).map(this::toDomain);
    }

    @Override
    public Long findEmpleadoIdBySolicitudId(Long solicitudId) {
        return solicitudEmpleadoRepository.findAll().stream()
                .filter(link -> link.getSolicitudIden().getId().equals(solicitudId.intValue()))
                .findFirst()
                .map(link -> link.getEmpleadoIden().getId().longValue())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado para la solicitud con ID: " + solicitudId));
    }

    @Override
    public List<String> findAreaNamesBySolicitudId(Long solicitudId) {
        return solicitudesAreaRepository.findAll().stream()
                .filter(link -> link.getSolicitudIden().getId().equals(solicitudId.intValue()))
                .map(link -> link.getAreaIden().getNombreArea())
                .toList();
    }

    private SolicitudDomain toDomain(JpaSolicitudEntity entity) {
        return new SolicitudDomain(
                entity.getId().longValue(),
                entity.getIdenArea(),
                entity.getFechaSolicitud(),
                entity.getImprimioSolicitud() != null && entity.getImprimioSolicitud().equals("SI"),
                entity.getTiempoSolicitado(),
                entity.getNombreJefeInmediato(),
                entity.getIdenEmpresa().getId().longValue(),
                entity.getIdenTiposolicitud().getId().longValue(),
                entity.getHoraEntrada(),
                entity.getHoraSalida()
        );
    }
}
