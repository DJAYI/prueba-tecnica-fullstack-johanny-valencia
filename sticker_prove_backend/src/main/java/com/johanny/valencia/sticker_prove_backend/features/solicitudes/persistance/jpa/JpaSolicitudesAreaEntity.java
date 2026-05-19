package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.JpaAreaEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Solicitudes_Areas")
public class JpaSolicitudesAreaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEN", nullable = false)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "solicitud_IDEN")
    private JpaSolicitudEntity solicitudIden;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "area_IDEN")
    private JpaAreaEntity areaIden;


}