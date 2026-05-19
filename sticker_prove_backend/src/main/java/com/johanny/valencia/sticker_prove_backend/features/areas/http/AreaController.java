package com.johanny.valencia.sticker_prove_backend.features.areas.http;

import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_area_by_id.QueryAreaById;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_area_by_id.views.QueryAreaByIdView;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_areas_listed.QueryAreasListed;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.use_cases.query_areas_listed.views.QueryAreasListedView;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/areas")
public class AreaController {

    private final QueryAreaById queryAreaById;
    private final QueryAreasListed queryAreasListed;

    public AreaController(QueryAreaById queryAreaById, QueryAreasListed queryAreasListed) {
        this.queryAreaById = queryAreaById;
        this.queryAreasListed = queryAreasListed;
    }

    @GetMapping
    public ResponseEntity<QueryAreasListedView> retrieveAreasListed(){
        return ResponseEntity.ok(queryAreasListed.execute());
    }

    @GetMapping("/{id}")
    public ResponseEntity<QueryAreaByIdView> retrieveAreaById(@PathVariable Long id){
        return ResponseEntity.ok(queryAreaById.execute(id));
    }
}
