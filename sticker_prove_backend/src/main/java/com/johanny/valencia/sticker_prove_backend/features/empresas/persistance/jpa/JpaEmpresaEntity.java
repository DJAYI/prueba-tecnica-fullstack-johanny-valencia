package com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "Empresas", schema = "dbo")
public class JpaEmpresaEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empresa_IDEN", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "direccion", nullable = false, length = 50)
    private String direccion;

    @Size(max = 20)
    @NotNull
    @Nationalized
    @Column(name = "nit", nullable = false, length = 20)
    private String nit;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "razonSocial", nullable = false, length = 50)
    private String razonSocial;

    @Size(max = 15)
    @NotNull
    @Nationalized
    @Column(name = "telefono", nullable = false, length = 15)
    private String telefono;

    @OneToMany(mappedBy = "idenEmpresa")
    private Set<JpaSolicitudEntity> solicitudes = new LinkedHashSet<>();


}