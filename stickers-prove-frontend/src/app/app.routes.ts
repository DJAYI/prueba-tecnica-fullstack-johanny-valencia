import { Routes } from '@angular/router';
import { VistaFormularioSticker } from './pages/vista-formulario-sticker/vista-formulario-sticker';
import { VistaPreliminarPage } from './pages/vista-preliminar-stickers/vista-preliminar-stickers';

export const routes: Routes = [
  {
    path: '',
    redirectTo: 'stickers',
    pathMatch: 'full',
  },
  {
    path: 'stickers',
    component: VistaFormularioSticker,
  },
  {
    path: 'vista-preliminar',
    component: VistaPreliminarPage,
  },
  {
    path: '**',
    redirectTo: '',
    pathMatch: 'full',
  },
];
