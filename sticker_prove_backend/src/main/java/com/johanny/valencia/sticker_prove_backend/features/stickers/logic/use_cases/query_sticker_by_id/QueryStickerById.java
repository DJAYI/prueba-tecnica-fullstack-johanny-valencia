package com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_id;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.SolicitudDomain;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_areas_by_solicitud_id.QueryAreasBySolicitudId;
import com.johanny.valencia.sticker_prove_backend.features.stickers.domain.StickerDomain;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.repository.IStickerRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.views.StickerDetailsView;

import java.util.List;

public class QueryStickerById {

    private final IStickerRepository stickerRepository;
    private final IEmpleadoRepository empleadoRepository;
    private final ISolicitudRepository solicitudRepository;
    private final QueryAreasBySolicitudId queryAreasBySolicitudId;
    private final IEmpresaRepository empresaRepository;

    public QueryStickerById(
            IStickerRepository stickerRepository,
            IEmpleadoRepository empleadoRepository,
            ISolicitudRepository solicitudRepository,
            QueryAreasBySolicitudId queryAreasBySolicitudId,
            IEmpresaRepository empresaRepository
    ) {
        this.stickerRepository = stickerRepository;
        this.empleadoRepository = empleadoRepository;
        this.solicitudRepository = solicitudRepository;
        this.queryAreasBySolicitudId = queryAreasBySolicitudId;
        this.empresaRepository = empresaRepository;
    }

    public StickerDetailsView execute(Long id) {
        if (id == null || id <= 0)
            throw new IllegalArgumentException("ID inválido para búsqueda");

        StickerDomain sticker = stickerRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sticker no encontrado con ID: " + id));

        EmpleadoDomain empleado = empleadoRepository.findById(sticker.getEmpleadoId())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado para el sticker con ID: " + id));

        SolicitudDomain solicitud = null;
        List<String> areaNames = List.of();
        String empresaName = null;
        if (sticker.getSolicitudId() != null) {
            solicitud = solicitudRepository.findById(sticker.getSolicitudId()).orElse(null);
            if (solicitud != null) {
                areaNames = queryAreasBySolicitudId.execute(sticker.getSolicitudId()).areas();
                empresaName = empresaRepository.findById(solicitud.getEmpresaId())
                        .map(emp -> emp.getSocialReason())
                        .orElse(null);
            }
        }

        return buildView(sticker, empleado, solicitud, areaNames, empresaName);
    }

    public static StickerDetailsView buildView(StickerDomain sticker, EmpleadoDomain empleado,
                                         SolicitudDomain solicitud, List<String> areaNames,
                                         String empresaName) {
        var empleadoResumen = new StickerDetailsView.EmpleadoResumen(
                empleado.getFirstname(),
                empleado.getLastname(),
                empleado.getIdentificationNumber(),
                empleado.getImageUrl()
        );

        StickerDetailsView.SolicitudResumen solicitudResumen = null;
        if (solicitud != null) {
            solicitudResumen = new StickerDetailsView.SolicitudResumen(
                    solicitud.getSolicitudDate(),
                    solicitud.getRequestedTime(),
                    solicitud.getSolicitudTypeId(),
                    areaNames,
                    solicitud.getEntryTime(),
                    solicitud.getExitTime(),
                    empresaName
            );
        }

        return new StickerDetailsView(
                sticker.getId(),
                sticker.getEntryDate(),
                sticker.getExitDate(),
                sticker.getEntryTime(),
                sticker.getExitTime(),
                empleadoResumen,
                solicitudResumen,
                sticker.getIsTemporary(),
                sticker.getReturnedStickers(),
                sticker.getReturnDate()
        );
    }
}
