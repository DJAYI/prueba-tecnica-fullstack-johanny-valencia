export interface Empleado {
  id: number;

  firstname: string;
  lastname: string;

  identificationNumber: string;
  identificatonType: string;

  phoneNumber: string;
  bloodType: string;
  birthDate: string; // ISO date format: YYYY-MM-DD

  imageUrl: string;

  empresaId: number;
}
