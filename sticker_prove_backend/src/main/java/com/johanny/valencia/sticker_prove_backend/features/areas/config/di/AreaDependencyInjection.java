package com.johanny.valencia.sticker_prove_backend.features.areas.config.di;

import com.johanny.valencia.sticker_prove_backend.features.areas.logic.repository.IAreaRepository;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_area_by_id.QueryAreaById;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_areas_listed.QueryAreasListed;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AreaDependencyInjection {
    @Bean
    public QueryAreasListed queryAreasListed(IAreaRepository repository){
        return new QueryAreasListed(repository);
    }

    @Bean
    public QueryAreaById queryAreaById(IAreaRepository repository){
        return new QueryAreaById(repository);
    }
}
