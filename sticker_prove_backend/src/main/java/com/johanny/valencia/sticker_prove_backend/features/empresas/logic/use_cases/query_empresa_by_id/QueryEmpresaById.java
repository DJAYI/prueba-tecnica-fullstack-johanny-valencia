package com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_id;

import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_id.views.QueryEmpresaByIdView;

public class QueryEmpresaById {

    private final IEmpresaRepository empresaRepository;

    public QueryEmpresaById(IEmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public QueryEmpresaByIdView execute(Long id) {

        if (id == null || id <= 0) throw new IllegalArgumentException("ID inválido para búsqueda");

        return empresaRepository.findById(id)
                .map(e -> new QueryEmpresaByIdView(
                        e.getId(),
                        e.getSocialReason(),
                        e.getNit(),
                        e.getAddress(),
                        e.getPhoneNumber()
                ))
                .orElseThrow(() ->
                        new RuntimeException(
                                "Empresa no encontrada con ID: " + id
                        )
                );
    }
}