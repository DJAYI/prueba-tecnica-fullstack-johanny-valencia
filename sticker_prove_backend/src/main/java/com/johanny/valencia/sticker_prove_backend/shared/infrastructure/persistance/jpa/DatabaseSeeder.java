package com.johanny.valencia.sticker_prove_backend.shared.infrastructure.persistance.jpa;

import com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.JpaAreaEntity;
import com.johanny.valencia.sticker_prove_backend.features.areas.persistance.jpa.repository_implementations.IJpaAreaRepository;
import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.JpaEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.empleados.persistance.jpa.repository_implementations.IJpaEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.JpaEmpresaEntity;
import com.johanny.valencia.sticker_prove_backend.features.empresas.persistance.jpa.repository_implementations.IJpaEmpresaRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEmpleadoEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaSolicitudesAreaEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.JpaTipoSolicitudEntity;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations.IJpaSolicitudEmpleadoRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations.IJpaSolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations.IJpaSolicitudesAreaRepository;
import com.johanny.valencia.sticker_prove_backend.features.solicitudes.persistance.jpa.repository_implementations.IJpaTipoSolicitudRepository;
import com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.Sticker;
import com.johanny.valencia.sticker_prove_backend.features.stickers.persistance.jpa.repository_implementations.IJpaStickerRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
public class DatabaseSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DatabaseSeeder.class);

    private final IJpaTipoSolicitudRepository tipoSolicitudRepository;
    private final IJpaAreaRepository areaRepository;
    private final IJpaEmpresaRepository empresaRepository;
    private final IJpaEmpleadoRepository empleadoRepository;
    private final IJpaSolicitudRepository solicitudRepository;
    private final IJpaSolicitudEmpleadoRepository solicitudEmpleadoRepository;
    private final IJpaSolicitudesAreaRepository solicitudesAreaRepository;
    private final IJpaStickerRepository stickerRepository;

    @Override
    public void run(String... args) {
        if (tipoSolicitudRepository.count() > 0) {
            log.info("Database already seeded, skipping.");
            return;
        }
        seed();
    }

    @Transactional
    void seed() {
        log.info("Seeding database...");

        List<JpaTipoSolicitudEntity> tipos = seedTiposSolicitud();
        List<JpaAreaEntity> areas = seedAreas();
        List<JpaEmpresaEntity> empresas = seedEmpresas();
        List<JpaEmpleadoEntity> empleados = seedEmpleados(empresas);
        List<JpaSolicitudEntity> solicitudes = seedSolicitudes(empresas, tipos, areas, empleados);
        seedStickers(solicitudes);

        log.info("Database seeded successfully.");
    }

    private List<JpaTipoSolicitudEntity> seedTiposSolicitud() {
        var entidades = List.of(
                crearTipoSolicitud("PTP-01", "Permiso Temporal de Personas"),
                crearTipoSolicitud("PTP-02", "Permiso Temporal de Vehículos"),
                crearTipoSolicitud("PTP-03", "Permiso de Visitante"),
                crearTipoSolicitud("PTP-04", "Permiso de Contratista"),
                crearTipoSolicitud("PTP-05", "Acceso a Áreas Restringidas"),
                crearTipoSolicitud("PTP-06", "Reposición de Carnet")
        );
        return tipoSolicitudRepository.saveAllAndFlush(entidades);
    }

    private JpaTipoSolicitudEntity crearTipoSolicitud(String codigo, String nombre) {
        var e = new JpaTipoSolicitudEntity();
        e.setCodiFormato(codigo);
        e.setNombre(nombre);
        return e;
    }

    private List<JpaAreaEntity> seedAreas() {
        var entidades = List.of(
                crearArea("ZP", "ZP"),
                crearArea("P", "P"),
                crearArea("Rp", "Rp"),
                crearArea("Rs", "Rs"),
                crearArea("An", "An"),
                crearArea("Ai", "Ai")
        );
        return areaRepository.saveAllAndFlush(entidades);
    }

    private JpaAreaEntity crearArea(String nombre, String carnet) {
        var e = new JpaAreaEntity();
        e.setNombreArea(nombre);
        e.setCarnet(carnet);
        return e;
    }

    private List<JpaEmpresaEntity> seedEmpresas() {
        var entidades = List.of(
                crearEmpresa("Constructora ABC S.A.", "900123456-7", "Calle 100 #15-20 Piso 5", "6017451234"),
                crearEmpresa("Servicios Generales XYZ Ltda.", "800987654-3", "Av. Caracas #45-67", "6013456789"),
                crearEmpresa("Transportes Rápidos S.A.S.", "901456789-0", "Cra 7 #72-35", "6012345678")
        );
        return empresaRepository.saveAllAndFlush(entidades);
    }

    private JpaEmpresaEntity crearEmpresa(String razonSocial, String nit, String direccion, String telefono) {
        var e = new JpaEmpresaEntity();
        e.setRazonSocial(razonSocial);
        e.setNit(nit);
        e.setDireccion(direccion);
        e.setTelefono(telefono);
        return e;
    }

    private List<JpaEmpleadoEntity> seedEmpleados(List<JpaEmpresaEntity> empresas) {
        var e1 = crearEmpleado(
                "Carlos Andrés", "Gómez López", "CC", 1234567890L,
                "Bogotá", "Calle 123 #45-67", "3001112233",
                LocalDate.of(1990, 3, 15), "Bogotá", 1,
                "C2", "O+", empresas.get(0).getId()
        );

        var e2 = crearEmpleado(
                "María Fernanda", "Ruiz Martínez", "CC", 2345678901L,
                "Medellín", "Cra 50 #10-25", "3102223344",
                LocalDate.of(1988, 7, 22), "Medellín", 1,
                "B1", "A+", empresas.get(0).getId()
        );

        var e3 = crearEmpleado(
                "Juan David", "Torres Rojas", "CC", 3456789012L,
                "Cali", "Av. Sexta #23-45", "3203334455",
                LocalDate.of(1992, 11, 8), "Cali", 2,
                "C1", "B+", empresas.get(0).getId()
        );

        var e4 = crearEmpleado(
                "Laura Valentina", "Díaz Herrera", "CC", 4567890123L,
                "Bogotá", "Transversal 34 #67-89", "3004445566",
                LocalDate.of(1995, 1, 30), "Bogotá", 1,
                "B1", "O-", empresas.get(1).getId()
        );

        var e5 = crearEmpleado(
                "Diego Alejandro", "Moreno Castro", "CC", 5678901234L,
                "Barranquilla", "Calle 76 #45-12", "3105556677",
                LocalDate.of(1985, 5, 14), "Barranquilla", 2,
                "C2", "AB+", empresas.get(1).getId()
        );

        var e6 = crearEmpleado(
                "Ana Sofía", "Vargas Ortiz", "CC", 6789012345L,
                "Cartagena", "Av. San Martín #8-20", "3206667788",
                LocalDate.of(1993, 9, 3), "Cartagena", 1,
                "B1", "A-", empresas.get(1).getId()
        );

        var e7 = crearEmpleado(
                "Pedro Luis", "Ramírez Suárez", "CC", 7890123456L,
                "Bogotá", "Cra 15 #100-35", "3007778899",
                LocalDate.of(1987, 12, 18), "Bogotá", 3,
                "C3", "O+", empresas.get(2).getId()
        );

        var e8 = crearEmpleado(
                "Camila Andrea", "Peña Jiménez", "CC", 8901234567L,
                "Medellín", "Calle 10 #43-22", "3108889900",
                LocalDate.of(1998, 6, 25), "Medellín", 1,
                "B1", "B-", empresas.get(2).getId()
        );

        return empleadoRepository.saveAllAndFlush(List.of(e1, e2, e3, e4, e5, e6, e7, e8));
    }

    private JpaEmpleadoEntity crearEmpleado(
            String nombres, String apellidos, String tipoIdentificacion,
            Long numeroIdentificacion, String ciudadExpedicion, String direccionResidencia,
            String telefono, LocalDate fechaNacimiento, String lugarNacimiento,
            int tipoContrato, String licenciaConduccion, String tipoSangre,
            Integer idenEmpresa
    ) {
        return JpaEmpleadoEntity.builder()
                .nombres(nombres)
                .apellidos(apellidos)
                .nombreCompleto(nombres + " " + apellidos)
                .tipoIdentificacion(tipoIdentificacion)
                .numeroIdentificacion(numeroIdentificacion)
                .ciudadExpedicion(ciudadExpedicion)
                .direccionResidencia(direccionResidencia)
                .telefono(new BigDecimal(telefono))
                .fechaNacimiento(fechaNacimiento)
                .lugarNacimiento(lugarNacimiento)
                .tipoContrato(tipoContrato)
                .licenciaConduccion(licenciaConduccion)
                .tipoSangre(tipoSangre)
                .idenEmpresa(idenEmpresa)
                .idenArp(1)
                .idenEps(1)
                .idenPension(1)
                .cateria("A")
                .build();
    }

    private List<JpaSolicitudEntity> seedSolicitudes(
            List<JpaEmpresaEntity> empresas,
            List<JpaTipoSolicitudEntity> tipos,
            List<JpaAreaEntity> areas,
            List<JpaEmpleadoEntity> empleados
    ) {
        var empresa1 = empresas.get(0);
        var empresa2 = empresas.get(1);
        var empresa3 = empresas.get(2);

        var e1 = empleados.get(0);
        var e2 = empleados.get(1);
        var e3 = empleados.get(2);
        var e4 = empleados.get(3);
        var e5 = empleados.get(4);
        var e6 = empleados.get(5);
        var e7 = empleados.get(6);
        var e8 = empleados.get(7);

        var solicitud1 = crearSolicitudBase(
                empresa1, tipos.get(0),
                "30 días", "Santiago Rincón",
                "07:00", "17:00",
                "facturacion@abc.com.co",
                "Supervisión de obra civil en zona de planta principal y áreas perimetrales.",
                "Empresa",
                areas.get(0).getId()
        );
        solicitud1 = solicitudRepository.saveAndFlush(solicitud1);
        vincularEmpleadosASolicitud(solicitud1, List.of(e1, e2));
        vincularAreasASolicitud(solicitud1, List.of(areas.get(0), areas.get(1)));

        var solicitud2 = crearSolicitudBase(
                empresa1, tipos.get(1),
                "15 días", "Santiago Rincón",
                "06:00", "18:00",
                "facturacion@abc.com.co",
                "Ingreso de vehículos de carga para transporte de materiales de construcción.",
                "Empresa",
                areas.get(0).getId()
        );
        solicitud2 = solicitudRepository.saveAndFlush(solicitud2);
        vincularEmpleadosASolicitud(solicitud2, List.of(e3));
        vincularAreasASolicitud(solicitud2, List.of(areas.get(0)));

        var solicitud3 = crearSolicitudBase(
                empresa2, tipos.get(2),
                "1 día", "Carolina Estrada",
                "08:00", "16:00",
                "facturacion@xyz.com.co",
                "Visita técnica de auditoría a instalaciones administrativas.",
                "Empresa",
                areas.get(0).getId()
        );
        solicitud3 = solicitudRepository.saveAndFlush(solicitud3);
        vincularEmpleadosASolicitud(solicitud3, List.of(e4));
        vincularAreasASolicitud(solicitud3, List.of(areas.get(0), areas.get(4)));

        var solicitud4 = crearSolicitudBase(
                empresa2, tipos.get(3),
                "60 días", "Carolina Estrada",
                "07:00", "17:00",
                "facturacion@xyz.com.co",
                "Contrato de mantenimiento preventivo de equipos industriales en áreas de producción y restringidas.",
                "Empresa",
                areas.get(1).getId()
        );
        solicitud4 = solicitudRepository.saveAndFlush(solicitud4);
        vincularEmpleadosASolicitud(solicitud4, List.of(e5, e6));
        vincularAreasASolicitud(solicitud4, List.of(areas.get(1), areas.get(2), areas.get(3)));

        var solicitud5 = crearSolicitudBase(
                empresa1, tipos.get(4),
                "7 días", "Santiago Rincón",
                "08:00", "20:00",
                "facturacion@abc.com.co",
                "Inspección de seguridad en áreas de proceso restringido y sala de servidores.",
                "Empresa",
                areas.get(2).getId()
        );
        solicitud5 = solicitudRepository.saveAndFlush(solicitud5);
        vincularEmpleadosASolicitud(solicitud5, List.of(e1));
        vincularAreasASolicitud(solicitud5, List.of(areas.get(2), areas.get(3)));

        var solicitud6 = crearSolicitudBase(
                empresa3, tipos.get(5),
                "5 días", "Oscar Méndez",
                "07:00", "17:00",
                "facturacion@rapidos.com.co",
                "Reposición de carnet extraviado para todas las áreas autorizadas.",
                "Empresa",
                areas.get(0).getId()
        );
        solicitud6 = solicitudRepository.saveAndFlush(solicitud6);
        vincularEmpleadosASolicitud(solicitud6, List.of(e7));
        vincularAreasASolicitud(solicitud6, List.of(
                areas.get(0), areas.get(1), areas.get(2),
                areas.get(3), areas.get(4), areas.get(5)
        ));

        var solicitud7 = crearSolicitudBase(
                empresa3, tipos.get(0),
                "90 días", "Oscar Méndez",
                "06:00", "14:00",
                "facturacion@rapidos.com.co",
                "Permiso temporal extendido para personal operativo en áreas de andenes e ingreso de insumos.",
                "Empresa",
                areas.get(4).getId()
        );
        solicitud7 = solicitudRepository.saveAndFlush(solicitud7);
        vincularEmpleadosASolicitud(solicitud7, List.of(e7, e8));
        vincularAreasASolicitud(solicitud7, List.of(areas.get(4), areas.get(5)));

        var solicitud8 = crearSolicitudBase(
                empresa3, tipos.get(2),
                "3 días", "Oscar Méndez",
                "09:00", "15:00",
                "facturacion@rapidos.com.co",
                "Visita de proveedor para revisión de inventario en zona de parqueo.",
                "Empresa",
                areas.get(0).getId()
        );
        solicitud8 = solicitudRepository.saveAndFlush(solicitud8);
        vincularEmpleadosASolicitud(solicitud8, List.of(e8));
        vincularAreasASolicitud(solicitud8, List.of(areas.get(0)));

        return List.of(solicitud1, solicitud2, solicitud3, solicitud4,
                solicitud5, solicitud6, solicitud7, solicitud8);
    }

    private JpaSolicitudEntity crearSolicitudBase(
            JpaEmpresaEntity empresa,
            JpaTipoSolicitudEntity tipoSolicitud,
            String tiempoSolicitado,
            String nombreJefeInmediato,
            String horaEntrada,
            String horaSalida,
            String correoFacturacion,
            String actividadRealizar,
            String solicitadoPor,
            Integer idenArea
    ) {
        var s = new JpaSolicitudEntity();
        s.setIdenEmpresa(empresa);
        s.setIdenTiposolicitud(tipoSolicitud);
        s.setFechaSolicitud(LocalDateTime.now());
        s.setTiempoSolicitado(tiempoSolicitado);
        s.setNombreJefeInmediato(nombreJefeInmediato);
        s.setHoraEntrada(horaEntrada);
        s.setHoraSalida(horaSalida);
        s.setCorreoFacturacion(correoFacturacion);
        s.setActividadRealizar(actividadRealizar);
        s.setSolicitadoPor(solicitadoPor);
        s.setIdenArea(idenArea);
        s.setImprimioSolicitud("N");
        return s;
    }

    private void vincularEmpleadosASolicitud(JpaSolicitudEntity solicitud, List<JpaEmpleadoEntity> empleados) {
        for (var empleado : empleados) {
            var link = new JpaSolicitudEmpleadoEntity();
            link.setSolicitudIden(solicitud);
            link.setEmpleadoIden(empleado);
            solicitudEmpleadoRepository.saveAndFlush(link);
        }
    }

    private void vincularAreasASolicitud(JpaSolicitudEntity solicitud, List<JpaAreaEntity> areas) {
        for (var area : areas) {
            var link = new JpaSolicitudesAreaEntity();
            link.setSolicitudIden(solicitud);
            link.setAreaIden(area);
            solicitudesAreaRepository.saveAndFlush(link);
        }
    }

    private void seedStickers(List<JpaSolicitudEntity> solicitudes) {
        var today = LocalDate.now();

        var solicitud1 = solicitudes.get(0);
        var solicitud2 = solicitudes.get(1);
        var solicitud4 = solicitudes.get(3);
        var solicitud5 = solicitudes.get(4);
        var solicitud7 = solicitudes.get(6);

        var empS1_0 = empleadoBySolicitud(solicitud1, 0);
        var empS1_1 = empleadoBySolicitud(solicitud1, 1);
        var empS2_0 = empleadoBySolicitud(solicitud2, 0);
        var empS4_0 = empleadoBySolicitud(solicitud4, 0);
        var empS4_1 = empleadoBySolicitud(solicitud4, 1);
        var empS5_0 = empleadoBySolicitud(solicitud5, 0);
        var empS7_0 = empleadoBySolicitud(solicitud7, 0);
        var empS7_1 = empleadoBySolicitud(solicitud7, 1);

        var stickers = List.of(
                crearSticker(empS1_0, solicitud1, today, today.plusDays(30), "07:00", "17:00", true),
                crearSticker(empS1_1, solicitud1, today, today.plusDays(30), "07:00", "17:00", true),
                crearSticker(empS2_0, solicitud2, today, today.plusDays(15), "06:00", "18:00", true),
                crearSticker(empS4_0, solicitud4, today, today.plusDays(60), "07:00", "17:00", true),
                crearSticker(empS4_1, solicitud4, today, today.plusDays(60), "07:00", "17:00", true),
                crearSticker(empS5_0, solicitud5, today, today.plusDays(7), "08:00", "20:00", true),
                crearSticker(empS7_0, solicitud7, today, today.plusDays(90), "06:00", "14:00", true),
                crearSticker(empS7_1, solicitud7, today, today.plusDays(90), "06:00", "14:00", true)
        );

        stickerRepository.saveAll(stickers);
    }

    private JpaEmpleadoEntity empleadoBySolicitud(JpaSolicitudEntity solicitud, int index) {
        var links = solicitudEmpleadoRepository.findAll().stream()
                .filter(link -> link.getSolicitudIden().getId().equals(solicitud.getId()))
                .toList();
        return links.get(index).getEmpleadoIden();
    }

    private Sticker crearSticker(JpaEmpleadoEntity empleado, JpaSolicitudEntity solicitud,
                                  LocalDate fechaEntrada, LocalDate fechaSalida,
                                  String horaEntrada, String horaSalida, boolean esTemporal) {
        var s = new Sticker();
        s.setIdenEmpleado(empleado);
        s.setIdenSolicitud(solicitud);
        s.setFechaEntrada(fechaEntrada);
        s.setFechaSalida(fechaSalida);
        s.setHoraEntrada(horaEntrada);
        s.setHoraSalida(horaSalida);
        s.setEsTemporal(esTemporal);
        s.setDevolvioStickers(false);
        return s;
    }

}
