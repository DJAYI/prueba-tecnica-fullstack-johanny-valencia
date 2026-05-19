package com.johanny.valencia.sticker_prove_backend.features.stickers.config.di;

import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.repository.IEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_areas_by_solicitud_id.QueryAreasBySolicitudId;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.repository.IStickerRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_empleado_id.QueryStickerByEmpleadoId;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_id.QueryStickerById;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_stickers_paginated.QueryStickersPaginated;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.register_new_sticker.RegisterNewSticker;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StickerDependencyInjection {

    @Bean
    RegisterNewSticker registerNewSticker(ISolicitudRepository solicitudRepository, IStickerRepository stickerRepository) {
        return new RegisterNewSticker(solicitudRepository, stickerRepository);
    }

    @Bean
    QueryStickerById queryStickerById(
            IStickerRepository stickerRepository,
            IEmpleadoRepository empleadoRepository,
            ISolicitudRepository solicitudRepository,
            QueryAreasBySolicitudId queryAreasBySolicitudId,
            IEmpresaRepository empresaRepository
    ) {
        return new QueryStickerById(stickerRepository, empleadoRepository, solicitudRepository, queryAreasBySolicitudId, empresaRepository);
    }

    @Bean
    QueryStickersPaginated queryStickersPaginated(
            IStickerRepository stickerRepository,
            IEmpleadoRepository empleadoRepository,
            ISolicitudRepository solicitudRepository,
            QueryAreasBySolicitudId queryAreasBySolicitudId,
            IEmpresaRepository empresaRepository
    ) {
        return new QueryStickersPaginated(stickerRepository, empleadoRepository, solicitudRepository, queryAreasBySolicitudId, empresaRepository);
    }

    @Bean
    QueryStickerByEmpleadoId queryStickerByEmpleadoId(
            IStickerRepository stickerRepository,
            IEmpleadoRepository empleadoRepository,
            ISolicitudRepository solicitudRepository,
            QueryAreasBySolicitudId queryAreasBySolicitudId,
            IEmpresaRepository empresaRepository
    ) {
        return new QueryStickerByEmpleadoId(stickerRepository, empleadoRepository, solicitudRepository, queryAreasBySolicitudId, empresaRepository);
    }
}
