package com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.Sticker;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Builder
@Getter
@Setter
@Entity
@Table(name = "Empleados")
public class JpaEmpleadoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empleado_IDEN", nullable = false)
    private Integer id;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "nombres", nullable = false, length = 50)
    private String nombres;

    @Size(max = 50)
    @NotNull
    @Nationalized
    @Column(name = "apellidos", nullable = false, length = 50)
    private String apellidos;

    @Size(max = 50)
    @Nationalized
    @Column(name = "nombreCompleto", length = 50)
    private String nombreCompleto;

    @Size(max = 10)
    @Nationalized
    @Column(name = "tipoIdentificacion", length = 10)
    private String tipoIdentificacion;

    @Column(name = "numeroIdentificacion")
    private Long numeroIdentificacion;

    @Size(max = 50)
    @Nationalized
    @Column(name = "ciudadExpedicion", length = 50)
    private String ciudadExpedicion;

    @Size(max = 50)
    @Nationalized
    @Column(name = "direccionResidencia", length = 50)
    private String direccionResidencia;

    @Column(name = "telefono", precision = 18)
    private BigDecimal telefono;

    @Column(name = "fechaNacimiento")
    private LocalDate fechaNacimiento;

    @Size(max = 50)
    @Nationalized
    @Column(name = "lugarNacimiento", length = 50)
    private String lugarNacimiento;

    @Column(name = "tipoContrato")
    private Integer tipoContrato;

    @Size(max = 50)
    @Nationalized
    @Column(name = "licenciaConduccion", length = 50)
    private String licenciaConduccion;

    @Column(name = "IDEN_arp")
    private Integer idenArp;

    @Column(name = "IDEN_eps")
    private Integer idenEps;

    @NotNull
    @Column(name = "IDEN_empresa", nullable = false)
    private Integer idenEmpresa;

    @Column(name = "IDEN_solicitud")
    private Integer idenSolicitud;

    @Column(name = "foto")
    private byte[] foto;

    @Size(max = 10)
    @Nationalized
    @Column(name = "cateria", length = 10)
    private String cateria;

    @Column(name = "IDEN_pension")
    private Integer idenPension;

    @Size(max = 10)
    @Nationalized
    @Column(name = "TipoSangre", length = 10)
    private String tipoSangre;

    @Size(max = 200)
    @Nationalized
    @Column(name = "UrlImagen", length = 200)
    private String urlImagen;

    @OneToMany(mappedBy = "empleadoIden")
    private Set<JpaSolicitudEmpleadoEntity> solicitudEmpleados = new LinkedHashSet<>();

    @OneToMany(mappedBy = "idenEmpleado")
    private Set<Sticker> stickers = new LinkedHashSet<>();


}