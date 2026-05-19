export interface Solicitud {
  solicitud_IDEN?: number;
  fechaSolicitud: Date | string;
  tiempoSolicitado: string;
  nombreJefeInmediato: string;
  IDEN_empresa: number;
  IDEN_tipoSolicitud: number;
  horaEntrada: string;
  horaSalida: string;
  actividadRealizar?: string;
  solicitadoPor?: string;
}

export interface TipoSolicitud {
  id: number;
  name: string;
  code: string;
}

export interface ListedTiposSolicitud {
  list: TipoSolicitud[];
}
