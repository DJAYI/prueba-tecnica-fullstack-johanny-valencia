import { Empleado } from './empleado.interface';
import { Solicitud } from './solicitud.interface';

export interface Sticker {
  id: number;

  entryDate: string; // ISO date format: YYYY-MM-DD
  exitDate: string; // ISO date format: YYYY-MM-DD

  entryTime: string;
  exitTime: string;

  empleadoId: number;
  solicitudId: number;

  isTemporary: boolean;
  returnedStickers: boolean;

  returnDate: string; // ISO date format: YYYY-MM-DD
}

export interface StickerDetails {
  id: number;
  entryDate: Date;
  exitDate: Date;
  entryTime: string;
  exitTime: string;
  empleado: EmpleadoResume;
  solicitud: SolicitudResume;
  isTemporary: boolean;
  returnedStickers: null;
  returnDate: null;
}

export interface EmpleadoResume {
  firstname: string;
  lastname: string;
  imageUrl: string;
  identificationNumber: string;
}

export interface SolicitudResume {
  requestDate: Date;
  timeRequested: string;
  requestTypeId: number;
  areas: string[];
  horaEntrada: string;
  horaSalida: string;
  empresaName: string;
}
