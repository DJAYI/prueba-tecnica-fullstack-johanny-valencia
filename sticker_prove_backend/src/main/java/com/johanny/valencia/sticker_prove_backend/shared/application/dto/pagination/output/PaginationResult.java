package com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output;

import java.util.List;

public record PaginationResult<T>(
        List<T> items,
        int total,
        int page,
        int pageSize
) {

}
