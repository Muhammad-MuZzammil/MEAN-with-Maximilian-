import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { GoodsComponent } from './goods/goods.component';
import { GoodsGridComponent } from './goods-grid/goods-grid.component';
import { GoodsDetailContainerComponent } from './goods-detail-container/goods-detail-container.component';
import { GoodsDetailComponent } from './goods-detail/goods-detail.component';
import { formatMessage } from 'devextreme/localization';

const Routes: Routes = [
  {
    path: 'goods',
    // data: {breadcrumb: corrLocalize('goodsCap')},
    component: GoodsComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: GoodsGridComponent
      },
      {
        path: ':id',
        component: GoodsDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: GoodsDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'goods',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},
            component: GoodsDetailComponent,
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
export class GoodsRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
