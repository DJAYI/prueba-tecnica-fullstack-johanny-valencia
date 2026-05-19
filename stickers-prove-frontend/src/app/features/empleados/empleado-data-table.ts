import {
  ChangeDetectionStrategy,
  Component,
  computed,
  effect,
  inject,
  input,
  model,
  output,
} from '@angular/core';
import { HlmButtonImports } from '@spartan-ng/helm/button';
import { HlmTableImports } from '@spartan-ng/helm/table';
import {
  type ColumnDef,
  createAngularTable,
  flexRenderComponent,
  FlexRenderDirective,
  getCoreRowModel,
} from '@tanstack/angular-table';
import { PaginationResult } from '../../shared/data/interfaces/pagination.interface';
import { EmpleadoService } from '../../data/services/empleado-service';
import { Empleado } from '../../data/interfaces/empleado.interface';
import { EmpresaService } from '../../data/services/empresa-service';

@Component({
  selector: 'app-action-cell',
  standalone: true,
  imports: [HlmButtonImports],
  template: `
    <button
      hlmBtn
      size="sm"
      [variant]="selected() ? 'ghost' : 'default'"
      type="button"
      [disabled]="selected()"
      (click)="select()"
    >
      {{ selected() ? 'Seleccionado' : 'Seleccionar' }}
    </button>
  `,
})
export class ActionCell {
  readonly empleado = input.required<Empleado>();
  readonly selectedRow = output<number>();
  readonly selected = input<boolean>(false);

  protected select(): void {
    this.selectedRow.emit(this.empleado().id);
  }
}

@Component({
  selector: 'app-empleado-data-table',
  standalone: true,
  imports: [FlexRenderDirective, HlmTableImports, HlmButtonImports],
  changeDetection: ChangeDetectionStrategy.OnPush,
  host: {
    class: 'block w-full',
  },
  template: `
    <div class="overflow-hidden rounded-md border">
      @defer {
        <div hlmTableContainer>
          <table hlmTable>
            <thead hlmTHead>
              @for (headerGroup of table.getHeaderGroups(); track headerGroup.id) {
                <tr hlmTr>
                  @for (header of headerGroup.headers; track header.id) {
                    <th hlmTh [attr.colSpan]="header.colSpan">
                      @if (!header.isPlaceholder) {
                        <ng-container
                          *flexRender="
                            header.column.columnDef.header;
                            props: header.getContext();
                            let headerText
                          "
                        >
                          <div [innerHTML]="headerText"></div>
                        </ng-container>
                      }
                    </th>
                  }
                </tr>
              }
            </thead>
            <tbody hlmTBody>
              @for (row of table.getRowModel().rows; track row.original.id) {
                <tr hlmTr [attr.data-state]="row.getIsSelected() && 'selected'">
                  @for (cell of row.getVisibleCells(); track cell.column.id) {
                    <td hlmTd>
                      <ng-container
                        *flexRender="
                          cell.column.columnDef.cell;
                          props: cell.getContext();
                          let cellContent
                        "
                      >
                        <div [innerHTML]="cellContent"></div>
                      </ng-container>
                    </td>
                  }
                </tr>
              } @empty {
                <tr hlmTr>
                  <td hlmTd class="h-24 text-center" [attr.colspan]="columns().length">
                    No hay empleados para mostrar.
                  </td>
                </tr>
              }
            </tbody>
          </table>
        </div>
      }
    </div>

    <div class="flex flex-col justify-between py-4 sm:flex-row sm:items-center">
      @if (table.getRowCount() > 0) {
        <div class="mt-2 flex space-x-2 sm:mt-0">
          <button
            size="sm"
            variant="outline"
            hlmBtn
            [disabled]="!table.getCanPreviousPage()"
            (click)="table.previousPage()"
          >
            Previous
          </button>
          <button
            size="sm"
            variant="outline"
            hlmBtn
            [disabled]="!table.getCanNextPage()"
            (click)="table.nextPage()"
          >
            Next
          </button>
        </div>
      } @else {
        <div class="flex h-full w-full items-center justify-center">
          <div class="text-muted-foreground text-sm">No hay registros</div>
        </div>
      }
    </div>
  `,
})
export class EmpleadoDataTableComponent {
  readonly data = model<PaginationResult<Empleado> | null>(null);

  private _empleadoService = inject(EmpleadoService);
  private _empresaService = inject(EmpresaService);

  readonly empleadoSeleccionada = this._empleadoService.empleadoSelectedReadonly;
  private readonly _empresaSelected = this._empresaService.empresaSelectedReadonly;

  constructor() {
    effect(() => {
      const empresa = this._empresaSelected();

      this._empleadoService.buscarPorEmpresaId(empresa?.id!).subscribe({
        next: (res) => this.data.update((current) => res),
      });
    });
  }

  protected readonly columns = computed<ColumnDef<Empleado>[]>(() => [
    {
      accessorKey: 'imageUrl',
      header: () => '<span class="font-medium">Foto del empleado</span>',
      cell: (info) =>
        `<img src=${info.getValue<string>() ?? 'https://www.citypng.com/public/uploads/preview/white-user-member-guest-icon-png-image-701751695037005zdurfaim0y.png'} class="aspect-square h-20 w-full object-contain" />`,
    },
    {
      id: 'fullname',
      accessorFn: (row) => `${row.firstname} ${row.lastname}`.toUpperCase(),
      header: () => '<span class="font-medium">Nombre completo</span>',
      cell: (info) => `<span class="font-medium">${info.getValue<string>()}</span>`,
    },

    {
      accessorKey: 'identificationNumber',
      header: () => '<span class="font-medium">Número de Documento</span>',
      cell: (info) =>
        `<span class="font-medium text-center w-full">${info.getValue<string>()}</span>`,
    },
    {
      accessorKey: 'identificatonType',
      header: () => '<span class="font-medium">Tipo de Documento</span>',
      cell: (info) => `<span class="font-medium">${info.getValue<string>()}</span>`,
    },

    {
      accessorKey: 'bloodType',
      header: () => '<span class="font-medium">Tipo de Sangre</span>',
      cell: (info) =>
        `<span class="font-medium text-center w-full">${info.getValue<string>()}</span>`,
    },
    {
      id: 'actions',
      header: 'Acciones',
      enableHiding: false,
      enableSorting: false,
      cell: ({ row }) =>
        flexRenderComponent(ActionCell, {
          inputs: {
            empleado: row.original,
            selected: this.empleadoSeleccionada()?.id === row.original.id,
          },
          outputs: {
            selectedRow: (id: number) => this.onEmpleadoSelected(id),
          },
        }),
    },
  ]);

  protected readonly table = createAngularTable(() => ({
    data: this.data()?.items || [],
    columns: this.columns(),
    getCoreRowModel: getCoreRowModel(),
    manualPagination: true,
    rowCount: this.data()?.total,
    pageCount: Math.ceil((this.data()?.total || 0) / (this.data()?.items.length || 1)),
  }));

  protected onEmpleadoSelected(id: number): void {
    const empleado = this.data()?.items.find((item) => item.id === id);
    if (empleado) {
      this._empleadoService.seleccionar(empleado?.id);
      console.log(empleado);
    }
  }
}
