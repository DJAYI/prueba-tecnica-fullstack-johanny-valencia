package com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresas_by_social_reason;

import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresas_by_social_reason.views.QueryEmpresasSocialReasonView;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;

import java.util.List;

public class QueryEmpresasBySocialReason {

    private final IEmpresaRepository empresaRepository;

    public QueryEmpresasBySocialReason(IEmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public PaginationResult<QueryEmpresasSocialReasonView> execute(
            String q,
            Pagination pagination
    ) {

        if (q == null || q.isBlank()) {
            throw new IllegalArgumentException("'query' param is required");
        }

        if (pagination.page() < 0) {
            throw new IllegalArgumentException("page must be >= 0");
        }

        if (pagination.size() <= 0) {
            throw new IllegalArgumentException("size must be > 0");
        }

        var result = this.empresaRepository.findBySocialReason(q, pagination);

        List<QueryEmpresasSocialReasonView> queryView = result.items()
                .stream()
                .map(e -> new QueryEmpresasSocialReasonView(
                        e.getSocialReason(),
                        e.getId()
                ))
                .toList();

        return new PaginationResult<>(
                queryView,
                result.total(),
                pagination.page(),
                pagination.size()
        );
    }
}