package com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.areas.domain.AreaDomain;
import com.johanny.valencia.sticker_prove_backend.features.areas.logic.repository.IAreaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class JpaAreaRepositoryImpl implements IAreaRepository {
    private final IJpaAreaRepository repository;

    public JpaAreaRepositoryImpl(IJpaAreaRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<AreaDomain> findAll() {
        return repository.findAll().stream()
                .map(
                        e -> new AreaDomain(e.getId().longValue(), e.getNombreArea(), e.getCarnet())
                ).toList();
    }

    @Override
    public Optional<AreaDomain> findById(Long id) {
        return repository.findById(id.intValue())
                .map(
                        e -> new AreaDomain(e.getId().longValue(), e.getNombreArea(), e.getCarnet())
                );
    }
}
