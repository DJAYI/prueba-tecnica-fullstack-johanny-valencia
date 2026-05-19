USE [master];
GO

DROP DATABASE IF EXISTS [SiscarV2];
GO

CREATE DATABASE [SiscarV2];
GO

USE [SiscarV2];
GO

/****** Object:  Table [dbo].[Areas]    Script Date: 14/05/2026 11:28:24 a. m. ******/
SET ANSI_NULLS ON

SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Areas](
    [area_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombreArea] [nvarchar](50) NOT NULL,
    [imagenLetra] [image] NULL,
    [Carnet] [nvarchar](3) NULL,
    CONSTRAINT [PK_Areas] PRIMARY KEY CLUSTERED
(
[area_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]

/****** Object:  Table [dbo].[Areas_Competentes]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Areas_Competentes](
    [areaCompetente_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombreAreaCompetente] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_Areas_Competentes] PRIMARY KEY CLUSTERED
(
[areaCompetente_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[ARP]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[ARP](
    [arp_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_ARP] PRIMARY KEY CLUSTERED
(
[arp_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Capacitaciones]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Capacitaciones](
    [capacitacion_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [ambiental] [nvarchar](10) NOT NULL,
    [carnetizacion] [nvarchar](10) NOT NULL,
    [operaciones] [nvarchar](10) NOT NULL,
    [saludOcupacional] [nvarchar](10) NOT NULL,
    [seguridad] [nvarchar](10) NOT NULL,
    [IDEN_empleado] [int] NOT NULL,
    [IDEN_solicitud] [int] NOT NULL,
    CONSTRAINT [PK_Capacitaciones] PRIMARY KEY CLUSTERED
(
[capacitacion_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Email]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Email](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [de] [nvarchar](50) NOT NULL,
    [para] [nvarchar](50) NOT NULL,
    [asunto] [nvarchar](50) NOT NULL,
    [IDEN_empleado] [int] NOT NULL,
    [IDEN_solicitud] [int] NOT NULL,
    [fechaEnvio] [datetime] NOT NULL,
    CONSTRAINT [PK_Email] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Empleados]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Empleados](
    [empleado_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombres] [nvarchar](50) NOT NULL,
    [apellidos] [nvarchar](50) NOT NULL,
    [nombreCompleto] [nvarchar](50) NULL,
    [tipoIdentificacion] [nvarchar](10) NULL,
    [numeroIdentificacion] [bigint] NULL,
    [ciudadExpedicion] [nvarchar](50) NULL,
    [direccionResidencia] [nvarchar](50) NULL,
    [telefono] [numeric](18, 0) NULL,
    [fechaNacimiento] [date] NULL,
    [lugarNacimiento] [nvarchar](50) NULL,
    [tipoContrato] [int] NULL,
    [licenciaConduccion] [nvarchar](50) NULL,
    [IDEN_arp] [int] NULL,
    [IDEN_eps] [int] NULL,
    [IDEN_empresa] [int] NOT NULL,
    [IDEN_solicitud] [int] NULL,
    [foto] [image] NULL,
    [cateria] [nvarchar](10) NULL,
    [IDEN_pension] [int] NULL,
    [TipoSangre] [nvarchar](10) NULL,
    [UrlImagen] [nvarchar](200) NULL,
    CONSTRAINT [PK_Empleados] PRIMARY KEY CLUSTERED
(
[empleado_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
    CONSTRAINT [UQ_Empleados_NumeroIdentificacion] UNIQUE NONCLUSTERED
(
[numeroIdentificacion] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]

/****** Object:  Table [dbo].[Empresas]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Empresas](
    [empresa_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [direccion] [nvarchar](50) NOT NULL,
    [nit] [nvarchar](20) NOT NULL,
    [razonSocial] [nvarchar](50) NOT NULL,
    [telefono] [nvarchar](15) NOT NULL,
    CONSTRAINT [PK_Empresas] PRIMARY KEY CLUSTERED
(
[empresa_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[EPS]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[EPS](
    [eps_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_EPS] PRIMARY KEY CLUSTERED
(
[eps_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[EventoUsuario]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[EventoUsuario](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [IDEN_usuario] [int] NOT NULL,
    [IDEN_TipoEvento] [int] NULL,
    [fecha] [datetime] NOT NULL,
    [IDEN_formulario] [int] NULL,
    [nombreEvento] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_EventoUsuario] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Faltas]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Faltas](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [faltaNivelUno] [bit] NULL,
    [descripcionNivelUno] [nvarchar](100) NULL,
    [faltaNivelDos] [bit] NULL,
    [descripcionNivelDos] [nvarchar](100) NULL,
    [numeroIdentificacion] [bigint] NULL,
    [IDEN_empleado] [int] NOT NULL,
    CONSTRAINT [PK_Faltas] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Formularios]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Formularios](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_Formularios] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Menu]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Menu](
    [IDEN] [int] NOT NULL,
    [descripcion] [nvarchar](50) NOT NULL,
    [padreId] [int] NOT NULL,
    [posicion] [int] NOT NULL,
    [icono] [image] NULL,
    [habilitado] [bit] NOT NULL,
    [IDEN_formulario] [int] NULL,
    [fechaCreacion] [datetime] NULL,
    [usuarioCreacion] [nvarchar](50) NULL,
    CONSTRAINT [PK_Menu] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]

/****** Object:  Table [dbo].[OpcionesPerfil]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[OpcionesPerfil](
    [IDEN_perfil] [int] NOT NULL,
    [IDEN_menu] [int] NOT NULL,
    [habilitado] [bit] NULL,
     CONSTRAINT [PK_OpcionesPerfil] PRIMARY KEY CLUSTERED
    (
    [IDEN_perfil] ASC,
[IDEN_menu] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Parametrizacion]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Parametrizacion](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [correoRemitente] [nvarchar](50) NOT NULL,
    [correoDestino] [nvarchar](50) NOT NULL,
    [clave] [nvarchar](50) NOT NULL,
    [servidor] [nvarchar](50) NOT NULL,
    [puerto] [int] NOT NULL,
    [activaSSL] [bit] NOT NULL,
    [UrlFotos] [nvarchar](200) NULL,
    CONSTRAINT [PK_Parametrizacion] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Pension]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Pension](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_Pension] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[PerfilesUsuarios]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[PerfilesUsuarios](
    [perfil_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_PerfilesUsuarios] PRIMARY KEY CLUSTERED
(
[perfil_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Personas]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Personas](
    [persona_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombres] [nvarchar](50) NOT NULL,
    [apellidos] [nvarchar](50) NOT NULL,
    [nombreCompleto] [nvarchar](50) NOT NULL,
    [direccion] [nvarchar](50) NOT NULL,
    [telefono] [int] NOT NULL,
    [IDEN_usuario] [int] NOT NULL,
    CONSTRAINT [PK_Personas] PRIMARY KEY CLUSTERED
(
[persona_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[PVP]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[PVP](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [matricula] [nvarchar](50) NOT NULL,
    [fechaSolicitud] [date] NOT NULL,
    [IDEN_empresa] [int] NOT NULL,
    [IDEN_area] [int] NOT NULL,
    [fechaVencimiento] [date] NOT NULL,
    [soat] [nvarchar](50) NULL,
    [empresaSoat] [nvarchar](50) NULL,
    [vencimientoSoat] [date] NULL,
    [poliza] [nvarchar](50) NULL,
    [estadoPoliza] [nvarchar](50) NULL,
    [VencimientoPoliza] [date] NULL,
    [estadoGases] [nvarchar](50) NULL,
    [VencimientoGases] [date] NULL,
    [FechaExpedicion] [date] NULL,
    [PuertaAcceso] [nvarchar](50) NULL,
    CONSTRAINT [PK_PVP] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[PVT]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[PVT](
    [PVT_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [puertaAcceso] [nvarchar](50) NULL,
    [placa] [nvarchar](50) NOT NULL,
    [fechaExpedicion] [date] NOT NULL,
    [vencimiento] [date] NOT NULL,
    [horaEntrada] [nvarchar](5) NOT NULL,
    [horaSalida] [nvarchar](5) NOT NULL,
    [IDEN_empleado] [int] NOT NULL,
    [IDEN_solicitud] [int] NOT NULL,
    [marcaVehiclo] [nvarchar](50) NULL,
    [NoImpronta] [nvarchar](50) NULL,
    [modelo] [nvarchar](50) NULL,
    CONSTRAINT [PK_PVT] PRIMARY KEY CLUSTERED
(
[PVT_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Requisitos_Primarios]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Requisitos_Primarios](
    [requisitoPrimario_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [cedula] [nvarchar](10) NOT NULL,
    [certificadoJudicial] [nvarchar](10) NOT NULL,
    [vigenciaCertificadoJudicial] [date] NOT NULL,
    [ARP] [nvarchar](10) NOT NULL,
    [vigenciaARP] [date] NOT NULL,
    [numeroConsignacion] [nvarchar](50) NOT NULL,
    [IDEN_empleado] [int] NOT NULL,
    [estadoConsignacion] [nvarchar](10) NOT NULL,
    [IDEN_solicitud] [int] NOT NULL,
    CONSTRAINT [PK_Requisitos] PRIMARY KEY CLUSTERED
(
[requisitoPrimario_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Requisitos_Secundarios]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Requisitos_Secundarios](
    [requisitoSecundario_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [estudioSeguridad] [nvarchar](10) NOT NULL,
    [vigenciaEstudioSeguridad] [date] NOT NULL,
    [IDEN_empleado] [int] NOT NULL,
    [IDEN_solicitud] [int] NOT NULL,
    CONSTRAINT [PK_Requisitos_Secundarios] PRIMARY KEY CLUSTERED
(
[requisitoSecundario_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Requisitos_Terciarios]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Requisitos_Terciarios](
    [requisitosTerciarios_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [IDEN_areaCompetente] [int] NOT NULL,
    [VoBoAreaCompetente] [nvarchar](10) NOT NULL,
    [VoBoJefeSeguridad] [nvarchar](10) NOT NULL,
    [IDEN_empleado] [int] NOT NULL,
    [IDEN_solicitud] [int] NOT NULL,
    CONSTRAINT [PK_Requisitos_Terciarios] PRIMARY KEY CLUSTERED
(
[requisitosTerciarios_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[SeguimientoVehiculo]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[SeguimientoVehiculo](
    [IdSeguimiento] [int] IDENTITY(1,1) NOT NULL,
    [IdVehiculo] [int] NOT NULL,
    [FechaIngreso] [datetime] NOT NULL,
    [FechaRetiro] [datetime] NULL,
    [Novedad] [nvarchar](max) NULL,
    [TiempoFuser] [nvarchar](50) NULL,
    [Derrame] [bit] NULL,
    [Incide] [bit] NULL,
    [Revision] [bit] NULL,
    [Otros] [bit] NULL,
    CONSTRAINT [PK_SeguimientoVehiculo] PRIMARY KEY CLUSTERED
(
[IdSeguimiento] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]

/****** Object:  Table [dbo].[Solicitud_Empleado]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Solicitud_Empleado](
    [empleado_IDEN] [int] NOT NULL,
    [solicitud_IDEN] [int] NOT NULL
) ON [PRIMARY]

/****** Object:  Table [dbo].[SolicitudEmpleado]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[SolicitudEmpleado](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [empleado_IDEN] [int] NOT NULL,
    [solicitud_IDEN] [int] NOT NULL,
    CONSTRAINT [PK_SolicitudEmpleado] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
    CONSTRAINT [IX_SolicitudEmpleado] UNIQUE NONCLUSTERED
(
    [empleado_IDEN] ASC,
[solicitud_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Solicitudes]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Solicitudes](
    [solicitud_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [IDEN_area] [int] NULL,
    [fechaSolicitud] [datetime] NOT NULL,
    [imprimioSolicitud] [nvarchar](2) NULL,
    [tiempoSolicitado] [nvarchar](50) NOT NULL,
    [nombreJefeInmediato] [nvarchar](50) NOT NULL,
    [IDEN_empresa] [int] NOT NULL,
    [IDEN_tipoSolicitud] [int] NOT NULL,
    [horaEntrada] [nvarchar](5) NOT NULL,
    [horaSalida] [nvarchar](50) NOT NULL,
    [correoFacturacion] [nvarchar](100) NULL,
    [actividadRealizar] [nvarchar](max) NULL,
    [solicitadoPor] [nvarchar](10) NULL,
    CONSTRAINT [PK_Solicitudes] PRIMARY KEY CLUSTERED
(
[solicitud_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]

/****** Object:  Table [dbo].[Solicitudes_Areas]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Solicitudes_Areas](
    [IDEN] [bigint] IDENTITY(1,1) NOT NULL,
    [solicitud_IDEN] [int] NULL,
    [area_IDEN] [int] NULL,
    CONSTRAINT [PK_Solicitudes_Areas] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
    CONSTRAINT [IX_Solicitudes_Areas] UNIQUE NONCLUSTERED
(
    [solicitud_IDEN] ASC,
[area_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Stickers]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Stickers](
    [sticker_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [fechaEntrada] [date] NOT NULL,
    [fechaSalida] [date] NOT NULL,
    [horaEntrada] [nvarchar](5) NOT NULL,
    [horaSalida] [nvarchar](5) NOT NULL,
    [IDEN_empleado] [int] NOT NULL,
    [IDEN_solicitud] [int] NULL,
    [devolvioStickers] [bit] NULL,
    [EsTemporal] [bit] NULL,
    [fechaDevolucion] [date] NULL,
    CONSTRAINT [PK_Stickers] PRIMARY KEY CLUSTERED
(
[sticker_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Table_1]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Table_1](
    [id] [int] NOT NULL,
    [des] [nchar](10) NULL,
    CONSTRAINT [PK_Table_1] PRIMARY KEY CLUSTERED
(
[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Tipos_Solicitud]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Tipos_Solicitud](
    [tipoSolicitud_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [codiFormato] [nvarchar](10) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_Tipos Solicitud] PRIMARY KEY CLUSTERED
(
[tipoSolicitud_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[TiposContratos]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[TiposContratos](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_TiposContratos] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[TiposEventos]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[TiposEventos](
    [IDEN] [int] IDENTITY(1,1) NOT NULL,
    [nombre] [nvarchar](50) NOT NULL,
    CONSTRAINT [PK_TiposEventos] PRIMARY KEY CLUSTERED
(
[IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Usuarios]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Usuarios](
    [usuario_IDEN] [int] IDENTITY(1,1) NOT NULL,
    [usuario] [nvarchar](50) NOT NULL,
    [clave] [nvarchar](50) NOT NULL,
    [IDEN_perfil] [int] NOT NULL,
    [nombres] [nvarchar](50) NULL,
    [apellidos] [nvarchar](50) NULL,
    [direccion] [nvarchar](50) NULL,
    [telefono] [nvarchar](20) NULL,
    CONSTRAINT [PK_Usuarios] PRIMARY KEY CLUSTERED
(
[usuario_IDEN] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY]

/****** Object:  Table [dbo].[Vehiculo]    Script Date: 14/05/2026 11:28:24 a. m. ******/
    SET ANSI_NULLS ON

    SET QUOTED_IDENTIFIER ON

CREATE TABLE [dbo].[Vehiculo](
    [IdVehiculo] [int] IDENTITY(1,1) NOT NULL,
    [Matricula] [nvarchar](100) NOT NULL,
    [IdEmpresa] [int] NOT NULL,
    [Equipo] [nvarchar](50) NOT NULL,
    [Marca] [nvarchar](50) NOT NULL,
    [Identificacion] [nvarchar](50) NOT NULL,
    [IdPermiso] [int] NOT NULL,
    [Foto] [image] NULL,
    [Modelo] [nvarchar](50) NULL,
    [Impronta] [nvarchar](50) NULL,
    CONSTRAINT [PK_Vehiculo] PRIMARY KEY CLUSTERED
(
[IdVehiculo] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY],
    CONSTRAINT [IX_Vehiculo] UNIQUE NONCLUSTERED
(
[Matricula] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
    ) ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]

ALTER TABLE [dbo].[Capacitaciones]  WITH CHECK ADD  CONSTRAINT [FK_Capacitaciones_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[Capacitaciones] CHECK CONSTRAINT [FK_Capacitaciones_Empleados]

ALTER TABLE [dbo].[Capacitaciones]  WITH CHECK ADD  CONSTRAINT [FK_Capacitaciones_Solicitudes] FOREIGN KEY([IDEN_solicitud])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[Capacitaciones] CHECK CONSTRAINT [FK_Capacitaciones_Solicitudes]

ALTER TABLE [dbo].[Email]  WITH CHECK ADD  CONSTRAINT [FK_Email_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])

ALTER TABLE [dbo].[Email] CHECK CONSTRAINT [FK_Email_Empleados]

ALTER TABLE [dbo].[Email]  WITH CHECK ADD  CONSTRAINT [FK_Email_Solicitudes] FOREIGN KEY([IDEN_solicitud])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[Email] CHECK CONSTRAINT [FK_Email_Solicitudes]

ALTER TABLE [dbo].[EventoUsuario]  WITH CHECK ADD  CONSTRAINT [FK_EventoUsuario_Formularios] FOREIGN KEY([IDEN_formulario])
    REFERENCES [dbo].[Formularios] ([IDEN])

ALTER TABLE [dbo].[EventoUsuario] CHECK CONSTRAINT [FK_EventoUsuario_Formularios]

ALTER TABLE [dbo].[EventoUsuario]  WITH CHECK ADD  CONSTRAINT [FK_EventoUsuario_TiposEventos] FOREIGN KEY([IDEN_TipoEvento])
    REFERENCES [dbo].[TiposEventos] ([IDEN])

ALTER TABLE [dbo].[EventoUsuario] CHECK CONSTRAINT [FK_EventoUsuario_TiposEventos]

ALTER TABLE [dbo].[EventoUsuario]  WITH NOCHECK ADD  CONSTRAINT [FK_EventoUsuario_Usuarios] FOREIGN KEY([IDEN_usuario])
    REFERENCES [dbo].[Usuarios] ([usuario_IDEN])

ALTER TABLE [dbo].[EventoUsuario] NOCHECK CONSTRAINT [FK_EventoUsuario_Usuarios]

ALTER TABLE [dbo].[Faltas]  WITH CHECK ADD  CONSTRAINT [FK_Faltas_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[Faltas] CHECK CONSTRAINT [FK_Faltas_Empleados]

ALTER TABLE [dbo].[Menu]  WITH CHECK ADD  CONSTRAINT [FK_Menu_Formularios] FOREIGN KEY([IDEN_formulario])
    REFERENCES [dbo].[Formularios] ([IDEN])

ALTER TABLE [dbo].[Menu] CHECK CONSTRAINT [FK_Menu_Formularios]

ALTER TABLE [dbo].[OpcionesPerfil]  WITH CHECK ADD  CONSTRAINT [FK_OpcionesPerfil_Menu] FOREIGN KEY([IDEN_menu])
    REFERENCES [dbo].[Menu] ([IDEN])

ALTER TABLE [dbo].[OpcionesPerfil] CHECK CONSTRAINT [FK_OpcionesPerfil_Menu]

ALTER TABLE [dbo].[OpcionesPerfil]  WITH CHECK ADD  CONSTRAINT [FK_OpcionesPerfil_PerfilesUsuarios] FOREIGN KEY([IDEN_perfil])
    REFERENCES [dbo].[PerfilesUsuarios] ([perfil_IDEN])

ALTER TABLE [dbo].[OpcionesPerfil] CHECK CONSTRAINT [FK_OpcionesPerfil_PerfilesUsuarios]

ALTER TABLE [dbo].[PVP]  WITH CHECK ADD  CONSTRAINT [FK_PVP_Areas] FOREIGN KEY([IDEN_area])
    REFERENCES [dbo].[Areas] ([area_IDEN])

ALTER TABLE [dbo].[PVP] CHECK CONSTRAINT [FK_PVP_Areas]

ALTER TABLE [dbo].[PVT]  WITH CHECK ADD  CONSTRAINT [FK_PVT_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[PVT] CHECK CONSTRAINT [FK_PVT_Empleados]

ALTER TABLE [dbo].[PVT]  WITH CHECK ADD  CONSTRAINT [FK_PVT_Solicitudes] FOREIGN KEY([IDEN_solicitud])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[PVT] CHECK CONSTRAINT [FK_PVT_Solicitudes]

ALTER TABLE [dbo].[Requisitos_Primarios]  WITH CHECK ADD  CONSTRAINT [FK_Requisitos_Primarios_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[Requisitos_Primarios] CHECK CONSTRAINT [FK_Requisitos_Primarios_Empleados]

ALTER TABLE [dbo].[Requisitos_Primarios]  WITH CHECK ADD  CONSTRAINT [FK_Requisitos_Primarios_Solicitudes] FOREIGN KEY([IDEN_solicitud])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[Requisitos_Primarios] CHECK CONSTRAINT [FK_Requisitos_Primarios_Solicitudes]

ALTER TABLE [dbo].[Requisitos_Secundarios]  WITH CHECK ADD  CONSTRAINT [FK_Requisitos_Secundarios_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[Requisitos_Secundarios] CHECK CONSTRAINT [FK_Requisitos_Secundarios_Empleados]

ALTER TABLE [dbo].[Requisitos_Secundarios]  WITH CHECK ADD  CONSTRAINT [FK_Requisitos_Secundarios_Solicitudes] FOREIGN KEY([IDEN_solicitud])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[Requisitos_Secundarios] CHECK CONSTRAINT [FK_Requisitos_Secundarios_Solicitudes]

ALTER TABLE [dbo].[Requisitos_Terciarios]  WITH CHECK ADD  CONSTRAINT [FK_Requisitos_Terciarios_Areas_Competentes] FOREIGN KEY([IDEN_areaCompetente])
    REFERENCES [dbo].[Areas_Competentes] ([areaCompetente_IDEN])

ALTER TABLE [dbo].[Requisitos_Terciarios] CHECK CONSTRAINT [FK_Requisitos_Terciarios_Areas_Competentes]

ALTER TABLE [dbo].[Requisitos_Terciarios]  WITH CHECK ADD  CONSTRAINT [FK_Requisitos_Terciarios_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[Requisitos_Terciarios] CHECK CONSTRAINT [FK_Requisitos_Terciarios_Empleados]

ALTER TABLE [dbo].[Requisitos_Terciarios]  WITH CHECK ADD  CONSTRAINT [FK_Requisitos_Terciarios_Solicitudes] FOREIGN KEY([IDEN_solicitud])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[Requisitos_Terciarios] CHECK CONSTRAINT [FK_Requisitos_Terciarios_Solicitudes]

ALTER TABLE [dbo].[SeguimientoVehiculo]  WITH CHECK ADD  CONSTRAINT [FK_SeguimientoVehiculo_Vehiculo] FOREIGN KEY([IdVehiculo])
    REFERENCES [dbo].[Vehiculo] ([IdVehiculo])

ALTER TABLE [dbo].[SeguimientoVehiculo] CHECK CONSTRAINT [FK_SeguimientoVehiculo_Vehiculo]

ALTER TABLE [dbo].[SolicitudEmpleado]  WITH CHECK ADD  CONSTRAINT [FK_SolicitudEmpleado_Empleados] FOREIGN KEY([empleado_IDEN])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[SolicitudEmpleado] CHECK CONSTRAINT [FK_SolicitudEmpleado_Empleados]

ALTER TABLE [dbo].[SolicitudEmpleado]  WITH CHECK ADD  CONSTRAINT [FK_SolicitudEmpleado_Solicitudes] FOREIGN KEY([solicitud_IDEN])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[SolicitudEmpleado] CHECK CONSTRAINT [FK_SolicitudEmpleado_Solicitudes]

ALTER TABLE [dbo].[Solicitudes]  WITH CHECK ADD  CONSTRAINT [FK_Solicitudes_Empresas] FOREIGN KEY([IDEN_empresa])
    REFERENCES [dbo].[Empresas] ([empresa_IDEN])

ALTER TABLE [dbo].[Solicitudes] CHECK CONSTRAINT [FK_Solicitudes_Empresas]

ALTER TABLE [dbo].[Solicitudes]  WITH CHECK ADD  CONSTRAINT [FK_Solicitudes_Tipos_Solicitud] FOREIGN KEY([IDEN_tipoSolicitud])
    REFERENCES [dbo].[Tipos_Solicitud] ([tipoSolicitud_IDEN])

ALTER TABLE [dbo].[Solicitudes] CHECK CONSTRAINT [FK_Solicitudes_Tipos_Solicitud]

ALTER TABLE [dbo].[Solicitudes_Areas]  WITH CHECK ADD  CONSTRAINT [FK_Solicitudes_Areas_Areas] FOREIGN KEY([area_IDEN])
    REFERENCES [dbo].[Areas] ([area_IDEN])

ALTER TABLE [dbo].[Solicitudes_Areas] CHECK CONSTRAINT [FK_Solicitudes_Areas_Areas]

ALTER TABLE [dbo].[Solicitudes_Areas]  WITH CHECK ADD  CONSTRAINT [FK_Solicitudes_Areas_Solicitudes] FOREIGN KEY([solicitud_IDEN])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[Solicitudes_Areas] CHECK CONSTRAINT [FK_Solicitudes_Areas_Solicitudes]

ALTER TABLE [dbo].[Stickers]  WITH CHECK ADD  CONSTRAINT [FK_Stickers_Empleados] FOREIGN KEY([IDEN_empleado])
    REFERENCES [dbo].[Empleados] ([empleado_IDEN])
    ON DELETE CASCADE

ALTER TABLE [dbo].[Stickers] CHECK CONSTRAINT [FK_Stickers_Empleados]

ALTER TABLE [dbo].[Stickers]  WITH CHECK ADD  CONSTRAINT [FK_Stickers_Solicitudes] FOREIGN KEY([IDEN_solicitud])
    REFERENCES [dbo].[Solicitudes] ([solicitud_IDEN])

ALTER TABLE [dbo].[Stickers] CHECK CONSTRAINT [FK_Stickers_Solicitudes]

ALTER TABLE [dbo].[Usuarios]  WITH CHECK ADD  CONSTRAINT [FK_Usuarios_PerfilesUsuarios] FOREIGN KEY([IDEN_perfil])
    REFERENCES [dbo].[PerfilesUsuarios] ([perfil_IDEN])

ALTER TABLE [dbo].[Usuarios] CHECK CONSTRAINT [FK_Usuarios_PerfilesUsuarios]

ALTER TABLE [dbo].[Vehiculo]  WITH CHECK ADD  CONSTRAINT [FK_Vehiculo_PVP] FOREIGN KEY([IdPermiso])
    REFERENCES [dbo].[PVP] ([IDEN])

ALTER TABLE [dbo].[Vehiculo] CHECK CONSTRAINT [FK_Vehiculo_PVP]

