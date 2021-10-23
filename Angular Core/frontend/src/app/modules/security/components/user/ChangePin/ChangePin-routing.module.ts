import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { formatMessage } from 'devextreme/localization';
import { ChangePinComponent } from './change-pin/change-pin.component';
import { ChangePinDetailComponent } from './change-pin-detail/change-pin-detail.component';
import { from } from 'rxjs';

const Routes: Routes = [
  {
    path: 'changepin',
    component: ChangePinComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        component: ChangePinDetailComponent,
        canActivateChild: [AuthGuard]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class ChangePinRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
