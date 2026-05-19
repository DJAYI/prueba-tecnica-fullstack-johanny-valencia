package com.johanny.valencia.sticker_prove_backend.features.areas.logic.repository;

import com.johanny.valencia.sticker_prove_backend.features.areas.domain.AreaDomain;

import java.util.List;
import java.util.Optional;

public interface IAreaRepository {
    List<AreaDomain> findAll();
    Optional<AreaDomain> findById(Long id);
}
