package com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.JpaAreaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaAreaRepository extends JpaRepository<JpaAreaEntity, Integer> {
}
