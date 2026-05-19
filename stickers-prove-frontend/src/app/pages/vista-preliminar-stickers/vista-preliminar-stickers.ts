import { Component, inject } from '@angular/core';
import { StickerDataTableComponent } from '../../features/stickers/stickers-data-table';
import { HlmCard } from '@spartan-ng/helm/card';
import { StickerService } from '../../data/services/sticker-service';
import { HlmH4, HlmH3 } from '@spartan-ng/helm/typography';
import { DatePipe } from '@angular/common';
import { HlmButton, HlmButtonImports } from '@spartan-ng/helm/button';

@Component({
  selector: 'pg-vista-preliminar',
  standalone: true,
  imports: [StickerDataTableComponent, HlmCard, HlmH4, DatePipe, HlmButtonImports],
  templateUrl: './vista-preliminar-stickers.html',
  providers: [],
  styles: [
    `
      @page {
        size: 135mm 70mm;
        margin: 0;
      }
      @media print {
        body * {
          visibility: hidden;
        }
        .no-imprimir,
        .no-imprimir * {
          display: none !important;
        }
        #sticker-card,
        #sticker-card * {
          visibility: visible;
        }
        #sticker-card {
          position: absolute;
          left: 0;
          top: 0;
          width: 135mm !important;
          height: 70mm !important;
          margin: 0 !important;
          padding: 16px !important;
          box-sizing: border-box;
          border: none !important;
          box-shadow: none !important;
          background-color: white !important;
          border: 1px black solid !important;
        }
        body {
          -webkit-print-color-adjust: exact !important;
          print-color-adjust: exact !important;
          background: white;
        }
      }
    `,
  ],
})
export class VistaPreliminarPage {
  private _stickerService = inject(StickerService);

  readonly _stickerDetails = this._stickerService.stickerSelectedReadonly;

  imprimirSticker() {
    window.print();
  }
}
