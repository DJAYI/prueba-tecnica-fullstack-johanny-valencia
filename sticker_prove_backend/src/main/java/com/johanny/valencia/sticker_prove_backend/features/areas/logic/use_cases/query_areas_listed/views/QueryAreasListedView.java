package com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_areas_listed.views;

import com.johanny.valencia.sticker_prove_backend.features.areas.domain.AreaDomain;

import java.util.List;

public record QueryAreasListedView (List<AreaDomain> list) {
}
