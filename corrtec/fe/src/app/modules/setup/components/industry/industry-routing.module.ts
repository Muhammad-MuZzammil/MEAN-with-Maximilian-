import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { IndustryComponent } from './industry/industry.component';
import { IndustryGridComponent } from './industry-grid/industry-grid.component';
import { IndustryDetailContainerComponent } from './industry-detail-container/industry-detail-container.component';
import { IndustryDetailComponent } from './industry-detail/industry-detail.component';
import { formatMessage } from 'devextreme/localization';
import { FileUploadComponent } from 'app/modules/common/components/CustomControls/file-upload/file-upload.component';

const Routes: Routes = [
  {
    path: 'industry',
    // data: {breadcrumb: corrLocalize('industryCap')},
    component: IndustryComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: IndustryGridComponent
      },
      {
        path: ':id',
        component: IndustryDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: IndustryDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'industry',
            pathMatch: 'full',
            //   data: {breadcrumb: corrLocalize('detailCap')},
            component: IndustryDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            //   data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class IndustryRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
