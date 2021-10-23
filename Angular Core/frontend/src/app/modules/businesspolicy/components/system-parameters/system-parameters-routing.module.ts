import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { formatMessage } from 'devextreme/localization';
import { SystemParametersComponent } from './system-parameters/system-parameters.component';
import { SystemParametersDetailComponent } from './system-parameters-detail/system-parameters-detail.component';
import { SystemParametersDetailContainerComponent } from './system-parameters-detail-container/system-parameters-detail-container.component';
import { SetupLogComponent } from 'app/modules/setup/components/log/setup-log/setup-log.component';

const Routes: Routes = [
  {
    path: 'sysparams',
    component: SystemParametersComponent,
    canActivate: [AuthGuard],
    // children: [
    //   {
    //     path: '',
    //     component: SystemParametersDetailContainerComponent,
    //     canActivateChild: [AuthGuard],
    //     children: [
    //       {
    //         path: '',
    //         // pathMatch: 'full',

    //         component: SystemParametersDetailComponent //,
    //         //canDeactivate: [CanDeactivateGuard]
    //       },
    //       {
    //         path: '1' + '/' + 'log',
    //         //  data: {breadcrumb: corrLocalize("logCap")},
    //         component: SetupLogComponent
    //       }
    //     ]
    //   }
    // ]
    children: [
      {
        path: '',
        component: SystemParametersDetailComponent,
        canActivateChild: [AuthGuard]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class SystemParametersRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
