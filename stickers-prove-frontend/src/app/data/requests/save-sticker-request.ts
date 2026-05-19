export interface RegisterNewSolicitudCommand {
  empresaId: number;
  areaIds: number[];

  fechaEntrada: string; // ISO date format: YYYY-MM-DD
  fechaSalida: string; // ISO date format: YYYY-MM-DD

  horaEntrada: string;
  horaSalida: string;

  tipoSolicitudId: number;
  empleadoId: number;
  isTemporal: boolean;
}
