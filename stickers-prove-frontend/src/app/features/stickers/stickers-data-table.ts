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
import { StickerService } from '../../data/services/sticker-service';
import { Sticker, StickerDetails } from '../../data/interfaces/sticker.interface';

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
  readonly stickerId = input.required<number>();
  readonly selectedRow = output<number>();
  readonly selected = input<boolean>(false);

  protected select(): void {
    this.selectedRow.emit(this.stickerId());
  }
}

@Component({
  selector: 'app-sticker-data-table',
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
                    No hay stickers para mostrar.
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
export class StickerDataTableComponent {
  readonly data = model<PaginationResult<StickerDetails> | null>(null);

  private _stickerService = inject(StickerService);

  readonly stickerSeleccionada = this._stickerService.stickerSelectedReadonly;

  constructor() {
    this._stickerService.obtenerStickersGenerados().subscribe({
      next: (res) => this.data.update((current) => res),
    });
  }

  protected readonly columns = computed<ColumnDef<StickerDetails>[]>(() => [
    {
      id: 'imagenEmpleado',
      header: 'Foto',
      accessorFn: (row) => row.empleado?.imageUrl, // Usamos optional chaining por seguridad
      cell: ({ getValue }) => {
        const src =
          getValue() ||
          'https://www.citypng.com/public/uploads/preview/white-user-member-guest-icon-png-image-701751695037005zdurfaim0y.png';
        return `<img 
        src=${src} 
        alt="Empleado" 
        class="aspect-square h-20 w-full object-contain" 
      />`;
      },
    },
    {
      id: 'empleado',
      header: 'Empleado',
      accessorFn: (row) => `${row.empleado.firstname} ${row.empleado.lastname}`,
      cell: ({ getValue }) => getValue(),
    },
    {
      id: 'requestDate',
      header: 'Fecha solicitud',
      accessorFn: (row) => this.formatDate(row.solicitud.requestDate),
      cell: ({ getValue }) => getValue(),
    },
    {
      id: 'areas',
      header: 'Áreas',
      accessorFn: (row) => this.formatAreas(row.solicitud.areas),
      cell: ({ getValue }) => getValue(),
    },
    {
      id: 'entry',
      header: 'Entrada',
      accessorFn: (row) => this.formatDateTime(row.entryDate, row.entryTime),
      cell: ({ getValue }) => getValue(),
    },
    {
      id: 'exit',
      header: 'Salida',
      accessorFn: (row) => this.formatDateTime(row.exitDate, row.exitTime),
      cell: ({ getValue }) => getValue(),
    },
    {
      id: 'status',
      header: 'Estado',
      accessorFn: (row) => this.formatStatus(row.isTemporary),
      cell: ({ getValue }) => getValue(),
    },
    {
      id: 'actions',
      header: 'Acciones',
      enableHiding: false,
      enableSorting: false,
      cell: ({ row }) =>
        flexRenderComponent(ActionCell, {
          inputs: {
            stickerId: row.original.id,
            selected: this.stickerSeleccionada()?.id === row.original.id,
          },
          outputs: {
            selectedRow: (id: number) => this.onStickerSelected(id),
          },
        }),
    },
  ]);

  private formatDate(value: string | Date | null | undefined): string {
    if (!value) {
      return '-';
    }

    const date = typeof value === 'string' ? new Date(value) : value;
    return new Intl.DateTimeFormat('es-ES', {
      day: '2-digit',
      month: '2-digit',
      year: 'numeric',
    }).format(date);
  }

  private formatDateTime(
    date: string | Date | null | undefined,
    time: string | null | undefined,
  ): string {
    const formattedDate = this.formatDate(date);
    if (!time || formattedDate === '-') {
      return formattedDate;
    }
    return `${formattedDate} ${time}`;
  }

  private formatAreas(areas: string[] | null | undefined): string {
    return areas && areas.length > 0 ? areas.join(', ') : '-';
  }

  private formatStatus(isTemporary: boolean): string {
    return isTemporary ? 'Temporal' : 'Permanente';
  }

  protected readonly table = createAngularTable(() => ({
    data: this.data()?.items || [],
    columns: this.columns(),
    getCoreRowModel: getCoreRowModel(),
    manualPagination: true,
    rowCount: this.data()?.total,
    pageCount: Math.ceil((this.data()?.total || 0) / (this.data()?.items.length || 1)),
  }));

  protected onStickerSelected(id: number): void {
    const details = this.data()?.items.find((item) => item.id === id);
    if (details) {
      this._stickerService.seleccionar(details.id);
    }
  }
}
