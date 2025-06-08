import { ApplicationConfig, provideZoneChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';

import { routes } from './app.routes';
import { provideIcons } from '@ng-icons/core';
import {
  heroArrowPath,
  heroBars3BottomLeft,
  heroChevronLeft,
  heroChevronRight,
  heroStar,
} from '@ng-icons/heroicons/outline';
import {
  heroCheckCircleSolid,
  heroHomeSolid,
  heroPlusCircleSolid,
  heroStarSolid,
  heroTrashSolid,
  heroUserCircleSolid,
} from '@ng-icons/heroicons/solid';
import {
  faSolidAddressCard,
  faSolidFilm,
  faSolidTv,
  faSolidUsers,
} from '@ng-icons/font-awesome/solid';
import { provideAnimationsAsync } from '@angular/platform-browser/animations/async';

export const appConfig: ApplicationConfig = {
  providers: [
    provideZoneChangeDetection({ eventCoalescing: true }),
    provideRouter(routes),
    provideHttpClient(),
    provideAnimationsAsync(),
    provideIcons({
      heroChevronLeft,
      heroChevronRight,
      heroUserCircleSolid,
      heroBars3BottomLeft,
      heroHomeSolid,
      faSolidAddressCard,
      faSolidFilm,
      faSolidTv,
      faSolidUsers,
      heroStar,
      heroStarSolid,
      heroTrashSolid,
      heroArrowPath,
      heroCheckCircleSolid,
      heroPlusCircleSolid,
    }),
  ],
};
