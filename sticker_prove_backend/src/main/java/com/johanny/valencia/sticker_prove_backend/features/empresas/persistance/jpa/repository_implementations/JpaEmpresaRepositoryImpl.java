package com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.empresas.domain.EmpresaDomain;
import com.johanny.valencia.sticker_prove_backend.features.empresas.logic.repository.IEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.input.Pagination;
import com.johanny.valencia.sticker_prove_backend.shared.application.dto.pagination.output.PaginationResult;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class JpaEmpresaRepositoryImpl implements IEmpresaRepository {
    private final IJpaEmpresaRepository empresaRepository;

    public JpaEmpresaRepositoryImpl(IJpaEmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    @Override
    public void save(EmpresaDomain empresa) {

    }

    @Override
    public Optional<EmpresaDomain> findByNit(String nit) {
        return empresaRepository.findByNit(nit).map(e -> new EmpresaDomain(
                (Long) e.getId().longValue(),
                e.getRazonSocial(),
                e.getNit(),
                e.getDireccion(),
                e.getTelefono()
        ));

    }

    @Override
    public Optional<EmpresaDomain> findById(Long id) {
        return empresaRepository.findById(id.intValue()).map(e -> new EmpresaDomain(
                e.getId().longValue(),
                e.getRazonSocial(),
                e.getNit(),
                e.getDireccion(),
                e.getTelefono()
        ));
    }

    @Override
    public PaginationResult<EmpresaDomain> findBySocialReason(
            String q,
            Pagination pagination
    ) {

        Pageable pageable = PageRequest.of(
                pagination.page(),
                pagination.size()
        );

        var result = empresaRepository
                .findByRazonSocialContainingIgnoreCase(
                        q,
                        pageable
                );

        return new PaginationResult<EmpresaDomain>(
                result.getContent()
                        .stream()
                        .map(e -> new EmpresaDomain(
                                e.getId().longValue(),
                                e.getRazonSocial(),
                                e.getNit(),
                                e.getDireccion(),
                                e.getTelefono()
                        ))
                        .toList(),
                (int) result.getTotalElements(),
                pagination.page(),
                pagination.size()
        );
    }

}
