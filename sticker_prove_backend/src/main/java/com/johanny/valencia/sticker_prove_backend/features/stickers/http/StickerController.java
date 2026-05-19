package com.johanny.valencia.sticker_prove_backend.features.stickers.http;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud.RegisterNewSolicitud;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud.commands.RegisterNewSolicitudCommand;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud.views.RegisterNewSolicitudView;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_empleado_id.QueryStickerByEmpleadoId;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_id.QueryStickerById;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_stickers_paginated.QueryStickersPaginated;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.register_new_sticker.RegisterNewSticker;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.register_new_sticker.commands.RegisterNewStickerCommand;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.register_new_sticker.views.RegisterNewStickerView;
import com.johanny.valencia.sticker_prove_backend.features.stickers.views.StickerDetailsView;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/stickers")
public class StickerController {

    private final RegisterNewSolicitud registerNewSolicitud;
    private final RegisterNewSticker registerNewSticker;
    private final QueryStickerById queryStickerById;
    private final QueryStickersPaginated queryStickersPaginated;
    private final QueryStickerByEmpleadoId queryStickerByEmpleadoId;

    public StickerController(
            RegisterNewSolicitud registerNewSolicitud,
            RegisterNewSticker registerNewSticker,
            QueryStickerById queryStickerById,
            QueryStickersPaginated queryStickersPaginated,
            QueryStickerByEmpleadoId queryStickerByEmpleadoId
    ) {
        this.registerNewSolicitud = registerNewSolicitud;
        this.registerNewSticker = registerNewSticker;
        this.queryStickerById = queryStickerById;
        this.queryStickersPaginated = queryStickersPaginated;
        this.queryStickerByEmpleadoId = queryStickerByEmpleadoId;
    }

    @PostMapping
    public ResponseEntity<RegisterNewStickerView> register(@RequestBody RegisterNewSolicitudCommand command) {
        RegisterNewSolicitudView solicitudView = registerNewSolicitud.execute(command);
        RegisterNewStickerView stickerView = registerNewSticker.execute(
                new RegisterNewStickerCommand(solicitudView.solicitudId(), command.isTemporal())
        );
        return ResponseEntity.ok(stickerView);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StickerDetailsView> retrieveById(@PathVariable Long id) {
        return ResponseEntity.ok(queryStickerById.execute(id));
    }

    @GetMapping
    public ResponseEntity<PaginationResult<StickerDetailsView>> retrievePaginated(Pageable pageable) {
        Pagination pagination = new Pagination(
                pageable.getPageNumber(),
                pageable.getPageSize()
        );
        return ResponseEntity.ok(queryStickersPaginated.execute(pagination));
    }
}
