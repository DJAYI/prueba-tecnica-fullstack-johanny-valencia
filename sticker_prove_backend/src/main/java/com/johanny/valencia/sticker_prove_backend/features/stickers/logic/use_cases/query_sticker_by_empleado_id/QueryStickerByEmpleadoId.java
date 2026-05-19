package com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_empleado_id;

import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_areas_by_solicitud_id.QueryAreasBySolicitudId;
import com.johanny.valencia.sticker_prove_backend.features.stickers.domain.StickerDomain;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.repository.IStickerRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.views.StickerDetailsView;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;

import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_id.QueryStickerById;

import java.util.List;
import java.util.Objects;

public class QueryStickerByEmpleadoId {

    private final IStickerRepository stickerRepository;
    private final IEmpleadoRepository empleadoRepository;
    private final ISolicitudRepository solicitudRepository;
    private final QueryAreasBySolicitudId queryAreasBySolicitudId;
    private final IEmpresaRepository empresaRepository;

    public QueryStickerByEmpleadoId(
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

    public PaginationResult<StickerDetailsView> execute(Long empleadoId, Pagination pagination) {
        if (empleadoId == null)
            throw new IllegalArgumentException("ID del empleado no puede ser nulo");
        if (empleadoId <= 0)
            throw new IllegalArgumentException("ID del empleado no puede ser negativo");
        if (pagination.page() < 0)
            throw new IllegalArgumentException("page must be >= 0");
        if (pagination.size() <= 0)
            throw new IllegalArgumentException("size must be > 0");

        PaginationResult<StickerDomain> result = stickerRepository.findByEmpleadoId(empleadoId, pagination);

        List<StickerDetailsView> details = result.items().stream()
                .map(sticker -> {
                    var empleado = empleadoRepository.findById(sticker.getEmpleadoId()).orElse(null);
                    if (empleado == null) return null;
                    var solicitud = sticker.getSolicitudId() != null
                            ? solicitudRepository.findById(sticker.getSolicitudId()).orElse(null)
                            : null;
                    List<String> areaNames = solicitud != null
                            ? queryAreasBySolicitudId.execute(solicitud.getId()).areas()
                            : List.of();
                    String empresaName = solicitud != null
                            ? empresaRepository.findById(solicitud.getEmpresaId())
                                .map(emp -> emp.getSocialReason()).orElse(null)
                            : null;
                    return QueryStickerById.buildView(sticker, empleado, solicitud, areaNames, empresaName);
                })
                .filter(Objects::nonNull)
                .toList();

        return new PaginationResult<>(
                details,
                result.total(),
                result.page(),
                result.pageSize()
        );
    }
}
