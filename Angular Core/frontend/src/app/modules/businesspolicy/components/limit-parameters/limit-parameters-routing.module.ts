import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { formatMessage } from 'devextreme/localization';
import { LimitParametersComponent } from './limit-parameters/limit-parameters.component';
import { LimitParametersDetailComponent } from './limit-parameters-detail/limit-parameters-detail.component';
import { LimitParametersDetailContainerComponent } from './limit-parameters-detail-container/limit-parameters-detail-container.component';

const Routes: Routes = [
  {
    path: 'limitparams',
    component: LimitParametersComponent,
    canActivate: [AuthGuard],
    // children: [
    //   {
    //     path: '',
    //     component: LimitParametersDetailContainerComponent,
    //     canActivateChild: [AuthGuard],
    //     children: [
    //       {
    //         path: '',
    //         // pathMatch: 'full',

    //         component: LimitParametersDetailComponent //,
    //         //canDeactivate: [CanDeactivateGuard]
    //       }
    //     ]
    //   }
    // ]
    children: [
      {
        path: '',
        component: LimitParametersDetailComponent,
        canActivateChild: [AuthGuard]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class LimitParametersRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
