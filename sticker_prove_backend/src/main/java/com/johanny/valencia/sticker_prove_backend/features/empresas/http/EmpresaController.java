package com.johanny.valencia.sticker_prove_backend.features.empresas.http;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.query_empleados_by_empresa_id.QueryEmpleadosByEmpresaId;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_id.QueryEmpresaById;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_id.views.QueryEmpresaByIdView;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_nit.QueryEmpresaByNit;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_nit.views.QueryEmpresaByNitView;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresas_by_social_reason.QueryEmpresasBySocialReason;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresas_by_social_reason.views.QueryEmpresasSocialReasonView;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/empresas")
public class EmpresaController {

    private final QueryEmpresaById queryEmpresaById;
    private final QueryEmpresaByNit queryEmpresaByNit;
    private final QueryEmpresasBySocialReason queryEmpresaBySocialReason;

    private final QueryEmpleadosByEmpresaId queryEmpleadosByEmpresaId;


    public EmpresaController(
            QueryEmpresaById queryEmpresaById,
            QueryEmpresaByNit queryEmpresaByNit,
            QueryEmpresasBySocialReason queryEmpresaBySocialReason, QueryEmpleadosByEmpresaId queryEmpleadosByEmpresaId
    ) {
        this.queryEmpresaById = queryEmpresaById;
        this.queryEmpresaByNit = queryEmpresaByNit;
        this.queryEmpresaBySocialReason = queryEmpresaBySocialReason;
        this.queryEmpleadosByEmpresaId = queryEmpleadosByEmpresaId;
    }

    @GetMapping("/nit/{nit}")
    public ResponseEntity<QueryEmpresaByNitView> retrieveByNit(
            @PathVariable String nit
    ) {

        QueryEmpresaByNitView response =
                queryEmpresaByNit.execute(nit);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/q")
    public ResponseEntity<
            PaginationResult<QueryEmpresasSocialReasonView>
            > retrieveBySocialReason(
            @RequestParam String socialReason,
            Pageable pageable
    ) {

        Pagination pagination = new Pagination(
                pageable.getPageNumber(),
                pageable.getPageSize()
        );

        PaginationResult<QueryEmpresasSocialReasonView> response =
                queryEmpresaBySocialReason.execute(
                        socialReason,
                        pagination
                );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<QueryEmpresaByIdView> retrieveById(
            @PathVariable Long id
    ) {

        QueryEmpresaByIdView response =
                queryEmpresaById.execute(id);

        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}/empleados")
    public ResponseEntity<PaginationResult<EmpleadoDomain>> retrieveEmpleadosByEmpresaId(
            @PathVariable Long id,
            Pageable pageable
    ) {
        Pagination pagination = new Pagination(
                pageable.getPageNumber(),
                pageable.getPageSize()
        );

        return ResponseEntity.ok(
                queryEmpleadosByEmpresaId.execute(id, pagination)
        );
    }
}