package com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository;

import com.johanny.valencia.sticker_prove_backend.features.empresas.domain.EmpresaDomain;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;

import java.util.Optional;

public interface IEmpresaRepository {
    void save (EmpresaDomain empresa);
    Optional<EmpresaDomain> findByNit(String nit);
    Optional<EmpresaDomain> findById(Long id);
    PaginationResult<EmpresaDomain> findBySocialReason(String q, Pagination pagination);
}
