package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.JpaEmpleadoEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "SolicitudEmpleado")
public class JpaSolicitudEmpleadoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "IDEN", nullable = false)
    private Integer id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "empleado_IDEN", nullable = false)
    private JpaEmpleadoEntity empleadoIden;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "solicitud_IDEN", nullable = false)
    private JpaSolicitudEntity solicitudIden;


}