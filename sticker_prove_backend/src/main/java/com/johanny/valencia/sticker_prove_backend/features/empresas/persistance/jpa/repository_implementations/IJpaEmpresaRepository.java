package com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.JpaEmpresaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface IJpaEmpresaRepository extends JpaRepository<JpaEmpresaEntity, Integer>, JpaSpecificationExecutor<JpaEmpresaEntity> {
    Optional<JpaEmpresaEntity> findByNit(String nit);

    Page<JpaEmpresaEntity> findByRazonSocialContainingIgnoreCase(String razonSocial, Pageable pageable);
}
