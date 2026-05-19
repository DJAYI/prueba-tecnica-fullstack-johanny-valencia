package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.domain.TipoSolicitudDomain;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.logic.repository.ITipoSolicitudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaTipoSolicitudRepositoryImpl implements ITipoSolicitudRepository {
    private final IJpaTipoSolicitudRepository repository;

    public JpaTipoSolicitudRepositoryImpl(IJpaTipoSolicitudRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<TipoSolicitudDomain> findAll() {
        return repository.findAll().stream().map(
                (e) -> new TipoSolicitudDomain(e.getId().longValue(), e.getCodiFormato(), e.getNombre())
        ).toList();
    }

    @Override
    public Optional<TipoSolicitudDomain> findById(Long id) {
        return repository.findById(id.intValue()).map(
                i -> new TipoSolicitudDomain(i.getId().longValue(), i.getCodiFormato(), i.getNombre())
        );
    }
}
