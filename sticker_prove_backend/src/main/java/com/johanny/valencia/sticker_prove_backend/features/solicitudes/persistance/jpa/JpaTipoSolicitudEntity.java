package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

@Getter
@Setter
@Entity
@Table(name = "Tipos_Solicitud", schema = "dbo")
public class JpaTipoSolicitudEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "tipoSolicitud_IDEN", nullable = false)
    private Integer id;

    @Size(max = 10)
    @NotNull
    @Nationalized
    @Column(name = "codiFormato", nullable = false, length = 10)
    private String codiFormato;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;


}