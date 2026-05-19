import { Component, effect, inject, model, signal, viewChild } from '@angular/core';
import { takeUntilDestroyed, toObservable } from '@angular/core/rxjs-interop';
import { FormsModule } from '@angular/forms';
import { NgIcon, provideIcons } from '@ng-icons/core';
import { lucideSearch } from '@ng-icons/lucide';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmDialog, HlmDialogImports } from '@spartan-ng/helm/dialog';
import { HlmField, HlmFieldGroup, HlmFieldLabel } from '@spartan-ng/helm/field';
import { HlmIconImports } from '@spartan-ng/helm/icon';
import { HlmInput } from '@spartan-ng/helm/input';
import { HlmH4 } from '@spartan-ng/helm/typography';
import { catchError, debounceTime, distinctUntilChanged, of, switchMap } from 'rxjs';
import { Empresa } from '../../data/interfaces/empresa.interface';
import { EmpresaService } from '../../data/services/empresa-service';
import { EmpresaDataTableComponent } from './empresa-data-table';
import { PaginationResult } from '../../shared/data/interfaces/pagination.interface';

@Component({
  selector: 'app-empresa-selector',
  standalone: true,
  imports: [
    FormsModule,
    HlmDialogImports,
    HlmButtonImports,
    NgIcon,
    HlmIconImports,
    HlmField,
    HlmFieldGroup,
    HlmFieldLabel,
    HlmInput,
    EmpresaDataTableComponent,
    HlmH4,
  ],
  providers: [provideIcons({ lucideSearch })],
  template: `
    <div class="flex flex-col gap-2">
      <p class="text-lg font-semibold">Seleccionar Empresa</p>

      <hlm-dialog #dialog>
        <span class="flex flex-col gap-4">
          <span class="max-w-sm w-full px-2 py-1 border rounded-sm h-10">
            {{ empresaSeleccionada()?.socialReason ?? '' }}
          </span>
          <button hlmBtn hlmDialogTrigger type="button" variant="default">
            <ng-icon hlm name="lucideSearch" [size]="'sm'" />
            Buscar Empresa
          </button>
        </span>

        <hlm-dialog-content class="flex flex-col gap-4" *hlmDialogPortal>
          <hlm-dialog-header>
            <h4 hlmH4 class="text-xl font-semibold">Búsqueda de empresas por razón social</h4>
          </hlm-dialog-header>

          <div class="flex flex-col gap-2 py-2">
            <hlm-field-group>
              <hlm-field>
                <label hlmFieldLabel for="social-reason">Razón social</label>
                <input
                  hlmInput
                  id="social-reason"
                  placeholder="Búsqueda por razón social de empresa"
                  autocomplete="off"
                  [ngModel]="razonSocial()"
                  (ngModelChange)="razonSocial.set($event)"
                />
              </hlm-field>
            </hlm-field-group>
          </div>

          <div class="flex flex-col gap-3">
            <label hlmFieldLabel>Listado de empresas</label>
            <app-empresa-data-table
              [(data)]="empresas"
              [empresaSeleccionada]="empresaSeleccionada()"
            />
          </div>
        </hlm-dialog-content>
      </hlm-dialog>
    </div>
  `,
})
export class EmpresaSelectorDialogComponent {
  private readonly _empresaService = inject(EmpresaService);

  readonly razonSocial = model('');
  readonly empresas = model<PaginationResult<Empresa> | null>(null);
  readonly empresaSeleccionada = this._empresaService.empresaSelectedReadonly;

  empresaService = inject(EmpresaService);

  constructor() {
    toObservable(this.razonSocial)
      .pipe(
        debounceTime(1000),
        distinctUntilChanged(),
        switchMap((term) => {
          const query = term.trim();

          if (!query) {
            return of({
              items: [],
              total: 0,
              page: 0,
              size: 0,
            } as PaginationResult<Empresa>);
          }

          return this._empresaService.buscarPorRazonSocial(query).pipe(
            catchError(() =>
              of({
                items: [],
                total: 0,
                page: 0,
                size: 0,
              } as PaginationResult<Empresa>),
            ),
          );
        }),
        takeUntilDestroyed(),
      )
      .subscribe((result) => this.empresas.set(result));
  }
}
