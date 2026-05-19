package com.johanny.valencia.sticker_prove_backend.features.empleados.http;

import com.johanny.valencia.sticker_prove_backend.features.empleados.domain.EmpleadoDomain;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.query_empleado_by_id.QueryEmpleadoById;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.query_empleados_by_empresa_id.QueryEmpleadosByEmpresaId;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado.RegisterNewEmpleado;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado.commands.RegisterNewEmpleadoCommand;
import com.johanny.valencia.sticker_prove_backend.features.empleados.logic.use_cases.register_new_empleado.views.RegisterNewEmpleadoView;
import com.johanny.valencia.sticker_prove_backend.features.stickers.logic.use_cases.query_sticker_by_empleado_id.QueryStickerByEmpleadoId;
import com.johanny.valencia.sticker_prove_backend.features.stickers.views.StickerDetailsView;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/empleados")
public class EmpleadosController {

    private final QueryEmpleadoById queryEmpleadoById;
    private final QueryEmpleadosByEmpresaId queryEmpleadosByEmpresaId;
    private final RegisterNewEmpleado registerNewEmpleado;
    private final QueryStickerByEmpleadoId queryStickerByEmpleadoId;

    public EmpleadosController(
            QueryEmpleadoById queryEmpleadoById,
            QueryEmpleadosByEmpresaId queryEmpleadosByEmpresaId,
            RegisterNewEmpleado registerNewEmpleado, QueryStickerByEmpleadoId queryStickerByEmpleadoId
    ) {
        this.queryEmpleadoById = queryEmpleadoById;
        this.queryEmpleadosByEmpresaId = queryEmpleadosByEmpresaId;
        this.registerNewEmpleado = registerNewEmpleado;
        this.queryStickerByEmpleadoId = queryStickerByEmpleadoId;
    }

    @PostMapping
    public ResponseEntity<RegisterNewEmpleadoView> register(@RequestBody RegisterNewEmpleadoCommand command) {
        return ResponseEntity.ok(registerNewEmpleado.execute(command));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmpleadoDomain> retrieveById(@PathVariable Long id) {
        return ResponseEntity.ok(queryEmpleadoById.execute(id));
    }


    @GetMapping("/{empleadoId}/stickers")
    public ResponseEntity<PaginationResult<StickerDetailsView>> retrieveByEmpleadoId(
            @PathVariable Long empleadoId,
            Pageable pageable
    ) {
        Pagination pagination = new Pagination(
                pageable.getPageNumber(),
                pageable.getPageSize()
        );
        return ResponseEntity.ok(queryStickerByEmpleadoId.execute(empleadoId, pagination));
    }
}
