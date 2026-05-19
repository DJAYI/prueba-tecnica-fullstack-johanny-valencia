package com.johanny.valencia.sticker_prove_backend.features.stickers.logic.repository;

import com.johanny.valencia.sticker_prove_backend.features.stickers.domain.StickerDomain;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;

import java.util.Optional;

public interface IStickerRepository {
    StickerDomain save(StickerDomain domain, Long solicitudId);

    Optional<StickerDomain> findById(Long id);

    PaginationResult<StickerDomain> findAll(Pagination pagination);

    PaginationResult<StickerDomain> findByEmpleadoId(Long empleadoId, Pagination pagination);
}
