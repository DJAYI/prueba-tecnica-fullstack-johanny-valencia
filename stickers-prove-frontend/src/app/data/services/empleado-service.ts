import { inject, Injectable, signal } from '@angular/core';
import { catchError, Observable, of } from 'rxjs';
import { Empleado } from '../interfaces/empleado.interface';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';
import { PaginationResult } from '../../shared/data/interfaces/pagination.interface';

@Injectable({
  providedIn: 'root',
})
export class EmpleadoService {
  private _http = inject(HttpClient);
  private _apiUrl = environment.apiUrl;
  private _empleadoEndpoint = `${this._apiUrl}/empleados`;
  private _empresaEndpoint = `${this._apiUrl}/empresas`;
  private _empleadoSelected = signal<Empleado | null>(null);

  readonly empleadoSelectedReadonly = this._empleadoSelected.asReadonly();

  public seleccionar(id: number) {
    this.buscarPorId(id)
      .pipe(
        catchError((err) => {
          console.error(err);

          return of(null);
        }),
      )
      .subscribe((res) => {
        this._empleadoSelected.set(res);
        console.log(this._empleadoSelected());
      });
  }

  public buscarPorEmpresaId(empresaId: number): Observable<PaginationResult<Empleado>> {
    return this._http.get<PaginationResult<Empleado>>(
      `${this._empresaEndpoint}/${empresaId}/empleados`,
    );
  }

  public buscarPorId(id: number): Observable<Empleado> {
    return this._http.get<Empleado>(`${this._empleadoEndpoint}/${id}`);
  }

  public resetearEmpleadoSeleccionada() {
    this._empleadoSelected.set(null);
  }
}
