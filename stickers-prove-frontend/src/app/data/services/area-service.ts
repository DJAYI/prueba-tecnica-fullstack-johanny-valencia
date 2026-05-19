import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Area, ListedAreas } from '../interfaces/area.interface';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root',
})
export class AreaService {
  private _http = inject(HttpClient);
  private _endpoint = `${environment.apiUrl}/areas`;

  public buscarPorId(id: number): Observable<Area> {
    return this._http.get<Area>(`${this._endpoint}/${id}`);
  }

  public listar(): Observable<ListedAreas> {
    return this._http.get<ListedAreas>(this._endpoint);
  }
}
