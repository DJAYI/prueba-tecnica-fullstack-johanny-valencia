import { Component, computed, effect, inject, OnInit, signal } from '@angular/core';
import { HlmCard } from '@spartan-ng/helm/card';
import { EmpresaSelectorDialogComponent } from '../../features/empresas/empresa-selector-dialog';
import { HlmFieldImports } from '@spartan-ng/helm/field';
import { HlmCheckbox } from '@spartan-ng/helm/checkbox';
import { HlmLabel } from '@spartan-ng/helm/label';
import { HlmDatePickerImports } from '@spartan-ng/helm/date-picker';
import { HlmSeparator } from '@spartan-ng/helm/separator';
import { DateTime } from 'luxon';
import { HlmInput } from '@spartan-ng/helm/input';
import { HlmSelectImports } from '@spartan-ng/helm/select';
import { NgIcon, provideIcons } from '@ng-icons/core';
import { lucideBuilding2, lucideIdCard } from '@ng-icons/lucide';
import { TiposSolicitudService } from '../../data/services/tipos-solicitud-service';
import { catchError, map, of } from 'rxjs';
import { toSignal } from '@angular/core/rxjs-interop';
import { AreaService } from '../../data/services/area-service';
import { EmpresaService } from '../../data/services/empresa-service';
import { form, required, FormField } from '@angular/forms/signals';
import { EmpleadoService } from '../../data/services/empleado-service';
import { EmpleadoDataTableComponent } from '../../features/empleados/empleado-data-table';
import { StickerService } from '../../data/services/sticker-service';
import fo from '@angular/common/locales/fo';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { Area } from '../../data/interfaces/area.interface';
import { toast } from '@spartan-ng/brain/sonner';
import { HlmSpinner } from '@spartan-ng/helm/spinner';

@Component({
  selector: 'pg-vista-formulario-sticker',
  standalone: true,
  imports: [
    HlmCard,
    EmpresaSelectorDialogComponent,
    HlmFieldImports,
    HlmCheckbox,
    HlmLabel,
    HlmDatePickerImports,
    HlmSeparator,
    HlmInput,
    HlmSelectImports,
    NgIcon,
    FormField,
    EmpleadoDataTableComponent,
    HlmButtonImports,
    HlmSpinner,
  ],
  templateUrl: './vista-formulario-sticker.html',
  providers: [provideIcons({ lucideBuilding2, lucideIdCard })],
})
export class VistaFormularioSticker {
  private _tiposSolicitudService = inject(TiposSolicitudService);
  private _areasService = inject(AreaService);
  private _empresaService = inject(EmpresaService);
  private _empleadoService = inject(EmpleadoService);
  private _stickerService = inject(StickerService);

  readonly _empleadoSelected = this._empleadoService.empleadoSelectedReadonly;
  readonly _empresaSelected = this._empresaService.empresaSelectedReadonly;
  readonly saving = signal(false);

  protected _model = signal({
    empresaSelectedId: null as number | null,
    empleadoSelectedId: null as number | null,
    esTemporal: false,
    fechaEntrada: '',
    fechaSalida: '',
    horaEntrada: '',
    horaSalida: '',
    tipoSolicitudId: null as number | null,
    areaIds: [] as Area[],
  });

  protected readonly form = form(this._model, (schemaPath) => {
    required(schemaPath.empresaSelectedId, { message: 'La empresa es requerida' });
    required(schemaPath.fechaEntrada, { message: 'La fecha de entrada es obligatoria' });
    required(schemaPath.fechaSalida, { message: 'La fecha de salida es obligatoria' });
    required(schemaPath.horaEntrada, { message: 'La hora de entrada es obligatoria' });
    required(schemaPath.horaSalida, { message: 'La hora de salida es obligatoria' });
    required(schemaPath.tipoSolicitudId, { message: 'Seleccione un tipo de solicitud' });
    required(schemaPath.areaIds, { message: 'Debe seleccionar al menos un área' });
  });

  protected registrarSticker($event: Event) {
    $event.preventDefault();
    const model = this._model();

    const empresa = this._empresaSelected();
    const empleado = this._empleadoSelected();

    if (!empleado) {
      toast.error('El Empleado es requerido');
      return;
    }
    if (!empresa) {
      toast.error('La Empresa es requerida');
      return;
    }
    if (
      !model.fechaEntrada ||
      !model.fechaSalida ||
      model.fechaEntrada.length <= 0 ||
      model.fechaSalida.length <= 0
    ) {
      toast.error('Las Fechas de Permiso son requeridas');
      return;
    }
    if (!model.tipoSolicitudId) {
      toast.error('El Tipo de Solicitud es requerido');
      return;
    }
    if (model.areaIds.length <= 0) {
      toast.error('Almenos un área es requerida');
      return;
    }

    if (this.form().valid()) {
      this.saving.update((v) => !v);
      toast.loading('Registrando Sticker');
      this._stickerService
        .guardarSticker({
          empresaId: empresa.id,
          empleadoId: empleado.id,

          areaIds: model.areaIds.map((a) => a.id),

          fechaEntrada: model.fechaEntrada,
          fechaSalida: model.fechaSalida,

          horaEntrada: model.horaEntrada,
          horaSalida: model.horaSalida,

          tipoSolicitudId: model.tipoSolicitudId!,
          isTemporal: model.esTemporal,
        })
        .subscribe({
          next: (resp) => {
            this.saving.update((v) => !v);
            this._model.set({
              empresaSelectedId: null as number | null,
              empleadoSelectedId: null as number | null,
              esTemporal: false,
              fechaEntrada: '',
              fechaSalida: '',
              horaEntrada: '',
              horaSalida: '',
              tipoSolicitudId: null as number | null,
              areaIds: [] as Area[],
            });

            this.form().reset();

            this._empresaService.resetearEmpresaSeleccionada();
            this._empleadoService.resetearEmpleadoSeleccionada();
            toast.success('Sticker registrado de forma exitosa');
          },
          error: (err) => {
            this.saving.update((v) => !v);
            toast.error('Error al guardar', err);
          },
        });
    } else {
      toast.error('Formulario de registro de sticker invalido');
    }
  }

  public onDateChange(dates: [Date | undefined, Date | undefined] | null): void {
    if (dates) {
      const [start, end] = dates;

      const fechaEntradaStr = start ? (DateTime.fromJSDate(start).toISODate() ?? '') : '';
      const fechaSalidaStr = end ? (DateTime.fromJSDate(end).toISODate() ?? '') : '';

      this._model.update((current) => ({
        ...current,
        fechaEntrada: fechaEntradaStr,
        fechaSalida: fechaSalidaStr,
      }));
    } else {
      this._model.update((current) => ({
        ...current,
        fechaEntrada: '',
        fechaSalida: '',
      }));
    }
  }

  protected readonly _isFormDisabled = computed(() => this._empresaSelected() == null);

  constructor() {
    effect(() => {
      const empresa = this._empresaSelected();
      const empleado = this._empleadoSelected();

      this._model.update((current) => ({
        ...current,
        empresaSelectedId: empresa?.id ?? null,
        empleadoSelectedId: empleado?.id ?? null,
      }));
    });
  }

  protected readonly _tiposSolicitudReadonly = toSignal(
    this._tiposSolicitudService.listar().pipe(
      map((res) => res.list),
      catchError(() => of([])),
    ),
    { initialValue: [] },
  );

  protected readonly _areasReadonly = toSignal(
    this._areasService.listar().pipe(
      map((res) => res.list),
      catchError(() => of([])),
    ),
    { initialValue: [] },
  );

  public formatDates = (dates: [Date | undefined, Date | undefined]): string => {
    const [start, end] = dates;

    if (!start && !end) return '';
    if (!start) return '';
    if (!end) return DateTime.fromJSDate(start).toFormat('MMMM dd, yyyy');

    return [
      DateTime.fromJSDate(start).toFormat('MMMM dd, yyyy'),
      DateTime.fromJSDate(end).toFormat('MMMM dd, yyyy'),
    ].join(' - ');
  };

  public readonly itemTipoSolicitudToString = (value: number) =>
    this._tiposSolicitudReadonly().find((item) => item.id === value)?.name || '';

  public readonly itemAreaToString = (value: number) =>
    this._areasReadonly().find((item) => item.id === value)?.name || '';
}
