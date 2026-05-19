import { HttpClient } from '@angular/common/http';
import { inject, Injectable, signal } from '@angular/core';
import { environment } from '../../../environments/environment';
import { catchError, Observable, of } from 'rxjs';
import { Empresa } from '../interfaces/empresa.interface';
import { PaginationResult } from '../../shared/data/interfaces/pagination.interface';
import { EmpleadoService } from './empleado-service';

@Injectable({
  providedIn: 'root',
})
export class EmpresaService {
  private _empresaSelected = signal<Empresa | null>(null);
  readonly empresaSelectedReadonly = this._empresaSelected.asReadonly();

  private _http = inject(HttpClient);
  private _apiUrl = environment.apiUrl;
  private _endpoint = `${this._apiUrl}/empresas`;
  private _empleadoService = inject(EmpleadoService);

  public buscarPorRazonSocial(razonSocial: string): Observable<PaginationResult<Empresa>> {
    return this._http.get<PaginationResult<Empresa>>(
      `${this._endpoint}/q?socialReason=${razonSocial}`,
    );
  }

  public seleccionar(id: number) {
    this.buscarPorId(id)
      .pipe(
        catchError((err) => {
          console.error(err);

          return of(null);
        }),
      )
      .subscribe((res) => {
        this._empresaSelected.set(res);
        this._empleadoService.resetearEmpleadoSeleccionada();
      });
  }

  public buscarPorId(id: number): Observable<Empresa> {
    return this._http.get<Empresa>(`${this._endpoint}/${id}`);
  }

  public resetearEmpresaSeleccionada() {
    this._empresaSelected.set(null);
  }
}
