import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { SelectivePreloadingStrategy } from './app-preloading-strategy';
import { AuthGuard } from './guards/auth.guard';

import { WelcomeComponent } from './welcome/welcome.component';
import { CorrriskHomeComponent } from './welcome/corrrisk-home/corrrisk-home.component';
import { LoginComponent } from './modules/security/components/login/login.component';
import { TransactionDetailComponent } from './modules/operations/components/transaction/transaction-detail/transaction-detail.component';

export const appRoutes: Routes = [
  {
    path: '',
    redirectTo: 'login',
    pathMatch: 'full',
    canActivate: [AuthGuard]
  },

  { path: 'login', component: LoginComponent },
  {
    path: 'corrrisk',
    component: WelcomeComponent,
    children: [
      { path: '', component: CorrriskHomeComponent, pathMatch: 'full' },
      {
        path: 'search',
        loadChildren:
          './modules/global-search/global-search.module#CorrGlobalSearchModule',
        data: { preload: true }
      },
      {
        path: 'limitAvailabilityCheck',
        loadChildren:
          './modules/limits/component/limitAvailabilityCheck/limit-availability-check.module#LimitAvailabilityCheckModule',

        data: { preload: true }
      },
      {
        path: 'security',
        loadChildren: './modules/security/security.module#CorrSecurityModule',
        data: { preload: false }
      },
      {
        path: 'setup',
        loadChildren: './modules/setup/setup.module#CorrSetupModule',
        data: { preload: true }
      },
      {
        path: 'limit',
        loadChildren: './modules/limits/limits.module#CorrLimitModule',
        data: { preload: false }
      },
      {
        path: 'businesspolicy',
        loadChildren:
          './modules/businesspolicy/businesspolicy.module#CorrBusinessPolicyModule',
        data: { preload: false }
      },
      {
        path: 'operations',
        loadChildren:
          './modules/operations/operations.module#CorrOperationsModule',
        data: { preload: false }
      },

      {
        path: 'mis',
        loadChildren: './modules/mis/mis.module#CorrMISModule',
        data: { preload: false }
      }
    ]
  }
];

@NgModule({
  imports: [
    RouterModule.forRoot(appRoutes, {
      //  enableTracing: true, // <-- debugging purposes only
      // onSameUrlNavigation: 'reload',
      preloadingStrategy: SelectivePreloadingStrategy
    })
  ],
  exports: [RouterModule],
  providers: [SelectivePreloadingStrategy]
})
export class AppRoutingModule {}
