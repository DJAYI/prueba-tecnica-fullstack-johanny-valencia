package com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_nit;

import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.use_cases.query_empresa_by_nit.views.QueryEmpresaByNitView;

public class QueryEmpresaByNit {

    private final IEmpresaRepository empresaRepository;

    public QueryEmpresaByNit(IEmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    public QueryEmpresaByNitView execute(String nit) {

        if (nit == null || nit.isBlank()) {
            throw new IllegalArgumentException("NIT es requerido para búsqueda");
        }

        if (nit.length() <= 10) throw new IllegalArgumentException("NIT invalido");

        return empresaRepository.findByNit(nit)
                .map(e -> new QueryEmpresaByNitView(
                        e.getId(),
                        e.getSocialReason(),
                        e.getNit()
                ))
                .orElseThrow(() -> new RuntimeException("Empresa no encontrada con NIT " + nit));
    }
}