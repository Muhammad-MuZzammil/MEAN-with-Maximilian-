import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { formatMessage } from 'devextreme/localization';
import { ChangePasswordComponent } from './change-password/change-password.component';
import { ChangePasswordDetailComponent } from './change-password-detail/change-password-detail.component';

const Routes: Routes = [
  {
    path: 'changepassword',
    component: ChangePasswordComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        component: ChangePasswordDetailComponent,
        canActivateChild: [AuthGuard]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class ChangePasswordRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
