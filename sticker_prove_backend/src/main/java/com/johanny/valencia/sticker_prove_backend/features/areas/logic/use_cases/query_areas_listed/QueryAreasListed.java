package com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_areas_listed;

import com.johanny.valencia.sticker_prove_backend.features.areas.domain.AreaDomain;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.repository.IAreaRepository;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_areas_listed.views.QueryAreasListedView;

public class QueryAreasListed {
    private final IAreaRepository repository;

    public QueryAreasListed(IAreaRepository repository) {
        this.repository = repository;
    }

    public QueryAreasListedView execute() {

        return new QueryAreasListedView(repository.findAll().stream()
                .map((a) ->
                        new AreaDomain(a.getId(), a.getName(), a.getCarnetCode()))
                .toList());
    }
}
