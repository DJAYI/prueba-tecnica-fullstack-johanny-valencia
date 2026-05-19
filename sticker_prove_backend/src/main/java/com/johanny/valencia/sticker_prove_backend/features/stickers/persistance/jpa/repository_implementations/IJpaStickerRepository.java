package com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.repository_implementations;

import com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.Sticker;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IJpaStickerRepository extends JpaRepository<Sticker, Integer> {
    Page<Sticker> findByIdenEmpleado_Id(Integer empleadoId, Pageable pageable);
}
