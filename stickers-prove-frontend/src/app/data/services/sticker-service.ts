import { inject, Injectable, signal } from '@angular/core';
import { environment } from '../../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { catchError, Observable, of } from 'rxjs';
import { Area } from '../interfaces/area.interface';
import { Sticker, StickerDetails } from '../interfaces/sticker.interface';
import { RegisterNewSolicitudCommand } from '../requests/save-sticker-request';
import { PaginationResult } from '../../shared/data/interfaces/pagination.interface';

@Injectable({
  providedIn: 'root',
})
export class StickerService {
  private _http = inject(HttpClient);
  private _apiUrl = environment.apiUrl;
  private _stickerEndpoint = `${this._apiUrl}/stickers`;
  private _areasEndpoint = `${this._apiUrl}/areas`;
  private _stickerSelected = signal<StickerDetails | null>(null);

  readonly stickerSelectedReadonly = this._stickerSelected.asReadonly();

  public obtenerAreas(): Observable<Area[]> {
    return this._http.get<Area[]>(this._areasEndpoint);
  }

  public guardarSticker(req: RegisterNewSolicitudCommand) {
    return this._http.post<any>(`${this._stickerEndpoint}`, req);
  }

  public buscarPorId(id: number): Observable<StickerDetails> {
    return this._http.get<StickerDetails>(`${this._stickerEndpoint}/${id}`);
  }

  public obtenerStickersGenerados(): Observable<PaginationResult<StickerDetails>> {
    return this._http.get<PaginationResult<StickerDetails>>(this._stickerEndpoint);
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
        if (res) this._stickerSelected.set(res);
        console.log(this.stickerSelectedReadonly());
      });
  }
}
