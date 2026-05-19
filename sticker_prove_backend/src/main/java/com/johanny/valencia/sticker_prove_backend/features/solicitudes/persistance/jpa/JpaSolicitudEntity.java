package com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.JpaEmpresaEntity;
import com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.Sticker;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;
import org.jspecify.annotations.NonNull;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "Solicitudes", schema = "dbo")
public class JpaSolicitudEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "solicitud_IDEN", nullable = false)
    private Integer id;

    @Column(name = "IDEN_area")
    private Integer idenArea;

    @NotNull
    @Column(name = "fechaSolicitud", nullable = false)
    private LocalDateTime fechaSolicitud;

    @Size(max = 2)
    @Nationalized
    @Column(name = "imprimioSolicitud", length = 2)
    private String imprimioSolicitud;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "tiempoSolicitado", nullable = false, length = 50)
    private String tiempoSolicitado;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "nombreJefeInmediato", nullable = false, length = 50)
    private String nombreJefeInmediato;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDEN_empresa", nullable = false)
    private JpaEmpresaEntity idenEmpresa;

    @Size(max = 5)
    @NotNull
    @Nationalized
    @Column(name = "horaEntrada", nullable = false, length = 5)
    private String horaEntrada;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "horaSalida", nullable = false, length = 50)
    private String horaSalida;

    @Size(max = 100)
    @Nationalized
    @Column(name = "correoFacturacion", length = 100)
    private String correoFacturacion;

    @Nationalized
    @Lob
    @Column(name = "actividadRealizar")
    private String actividadRealizar;

    @Size(max = 10)
    @Nationalized
    @Column(name = "solicitadoPor", length = 10)
    private String solicitadoPor;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "IDEN_tipoSolicitud", nullable = false)
    private JpaTipoSolicitudEntity idenTiposolicitud;
    @NonNull
    @OneToMany
    @JoinColumn(name = "solicitud_IDEN")
    private Set<JpaSolicitudEmpleadoEntity> solicitudEmpleados = new LinkedHashSet<>();
    @NonNull
    @OneToMany(mappedBy = "solicitudIden")
    private Set<JpaSolicitudesAreaEntity> solicitudesAreas = new LinkedHashSet<>();
    @NonNull
    @OneToMany
    @JoinColumn(name = "IDEN_solicitud")
    private Set<Sticker> stickers = new LinkedHashSet<>();

}