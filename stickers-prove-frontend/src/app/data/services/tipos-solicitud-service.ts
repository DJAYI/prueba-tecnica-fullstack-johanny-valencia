import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ListedTiposSolicitud, TipoSolicitud } from '../interfaces/solicitud.interface';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root',
})
export class TiposSolicitudService {
  private _http = inject(HttpClient);
  private _endpoint = `${environment.apiUrl}/tipos-solicitud`;

  public buscarPorId(id: number): Observable<TipoSolicitud> {
    return this._http.get<TipoSolicitud>(`${this._endpoint}/${id}`);
  }

  public listar(): Observable<ListedTiposSolicitud> {
    return this._http.get<ListedTiposSolicitud>(this._endpoint);
  }
}
