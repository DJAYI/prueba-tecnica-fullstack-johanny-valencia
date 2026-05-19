package com.johanny.valencia.sticker_prove_backend.shared.infrastructure.http.res;

import org.springframework.http.HttpStatus;

public record HttpErrorResponse(
        String title,
        HttpStatus code,
        String path,
        String message
) {
}
