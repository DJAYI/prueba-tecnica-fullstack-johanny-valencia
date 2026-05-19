package com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudesAreaEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.jspecify.annotations.NonNull;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "Areas")
public class JpaAreaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "area_IDEN", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "nombreArea", nullable = false, length = 50)
    private String nombreArea;

    @Column(name = "imagenLetra")
    private byte[] imagenLetra;

    @Size(max = 3)
    @Nationalized
    @Column(name = "Carnet", length = 3)
    private String carnet;
    @NonNull
    @OneToMany(mappedBy = "areaIden")
    private Set<JpaSolicitudesAreaEntity> solicitudesAreas = new LinkedHashSet<>();


}