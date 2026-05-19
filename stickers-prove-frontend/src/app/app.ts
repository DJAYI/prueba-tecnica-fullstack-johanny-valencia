import { Component, signal } from '@angular/core';
import { RouterLink, RouterLinkActive, RouterOutlet } from '@angular/router';
import { provideIcons } from '@ng-icons/core';
import { HlmNavigationMenuImports } from '@spartan-ng/helm/navigation-menu';
import { HlmSeparator } from '@spartan-ng/helm/separator';
import { HlmToaster } from '@spartan-ng/helm/sonner';

@Component({
  selector: 'app-root',
  imports: [
    RouterOutlet,
    HlmNavigationMenuImports,
    RouterLink,
    RouterLinkActive,
    HlmSeparator,
    HlmToaster,
  ],
  templateUrl: './app.html',
  providers: [provideIcons({})],
  styleUrl: './app.css',
})
export class App {
  protected readonly title = signal('stickers-prove-frontend');
}
