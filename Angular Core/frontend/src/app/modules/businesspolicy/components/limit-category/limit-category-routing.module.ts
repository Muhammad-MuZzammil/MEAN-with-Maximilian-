import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../../../setup/components/log/setup-log/setup-log.component';
import { formatMessage } from 'devextreme/localization';
import { LimitCategoryComponent } from './limit-category/limit-category.component';
import { LimitCategoryGridComponent } from './limit-category-grid/limit-category-grid.component';
import { LimitCategoryDetailContainerComponent } from './limit-category-detail-container/limit-category-detail-container.component';
import { LimitCategoryDetailComponent } from './limit-category-detail/limit-category-detail.component';

const Routes: Routes = [
  {
    path: 'limitcategory',
   // data: { breadcrumb: 'limitcategory' },
    component: LimitCategoryComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: LimitCategoryGridComponent
      },
      {
        path: ':id',
        component: LimitCategoryDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
          //  data: { breadcrumb: corrLocalize('detail') },
            component: LimitCategoryDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          }
          // ,
          // {
          //   path: 'log',
          //   data: { breadcrumb: corrLocalize('log') },
          //   component: SetupLogComponent
          // }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule]
})
export class LimitCategoryRoutingModule {}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
