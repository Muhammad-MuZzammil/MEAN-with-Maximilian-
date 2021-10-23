import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { formatMessage } from 'devextreme/localization';
import { GlobalSearchComponent } from './global-search/global-search.component';
import { GlobalSearhDetailGridComponent } from './global-searh-detail-grid/global-searh-detail-grid.component';

const Routes: Routes = [
  {
    path: 'globalsearch',

    component: GlobalSearchComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        component: GlobalSearhDetailGridComponent,
        canActivateChild: [AuthGuard]
      },
      {
        path: 'transaction',
        component: GlobalSearhDetailGridComponent,
        canActivateChild: [AuthGuard]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class GlobalSearchRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
