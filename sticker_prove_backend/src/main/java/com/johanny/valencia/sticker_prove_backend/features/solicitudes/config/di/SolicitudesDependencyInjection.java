package com.johanny.valencia.sticker_prove_backend.features.solicitudes.config.di;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ISolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ITipoSolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_areas_by_solicitud_id.QueryAreasBySolicitudId;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipo_solicitud_by_id.QueryTipoSolicitudById;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.query_tipos_solicitud_listed.QueryTiposSolicitudListed;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.use_cases.register_new_solicitud.RegisterNewSolicitud;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SolicitudesDependencyInjection {

    @Bean
    QueryTiposSolicitudListed queryTiposSolicitudListed(ITipoSolicitudRepository repository) {
        return new QueryTiposSolicitudListed(repository);
    }

    @Bean
    QueryTipoSolicitudById queryTipoSolicitudById(ITipoSolicitudRepository repository) {
        return new QueryTipoSolicitudById(repository);
    }

    @Bean
    RegisterNewSolicitud registerNewSolicitud(ISolicitudRepository solicitudRepository) {
        return new RegisterNewSolicitud(solicitudRepository);
    }

    @Bean
    QueryAreasBySolicitudId queryAreasBySolicitudId(ISolicitudRepository solicitudRepository) {
        return new QueryAreasBySolicitudId(solicitudRepository);
    }
}
