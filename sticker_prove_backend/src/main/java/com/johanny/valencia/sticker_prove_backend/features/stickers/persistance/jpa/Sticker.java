package com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.JpaEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEntity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "Stickers")
public class Sticker {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "sticker_IDEN", nullable = false)
    private Integer id;

    @NotNull
    @Column(name = "fechaEntrada", nullable = false)
    private LocalDate fechaEntrada;

    @NotNull
    @Column(name = "fechaSalida", nullable = false)
    private LocalDate fechaSalida;

    @Size(max = 5)
    @NotNull
    @Nationalized
    @Column(name = "horaEntrada", nullable = false, length = 5)
    private String horaEntrada;

    @Size(max = 5)
    @NotNull
    @Nationalized
    @Column(name = "horaSalida", nullable = false, length = 5)
    private String horaSalida;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "IDEN_empleado", nullable = false)
    private JpaEmpleadoEntity idenEmpleado;

    @Column(name = "devolvioStickers")
    private Boolean devolvioStickers;

    @Column(name = "EsTemporal")
    private Boolean esTemporal;

    @Column(name = "fechaDevolucion")
    private LocalDate fechaDevolucion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "IDEN_solicitud")
    private JpaSolicitudEntity idenSolicitud;


}