import { NgModule } from '@angular/core';
import { Routes, RouterModule } from '@angular/router';
import { RegionGridComponent } from '../region/region-grid/region-grid.component';
import { RegionComponent } from './region/region.component';
import { RegionDetailContainerComponent } from './region-detail-container/region-detail-container.component';
import { RegionDetailComponent } from './region-detail/region-detail.component';
import { CountryListComponent } from '../country/country-list/country-list.component';
import { CanDeactivateGuard } from 'app/guards/can-deactivate.guard';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { formatMessage } from 'devextreme/localization';
import { CountryListForRegionComponent } from './country-list-for-region/country-list-for-region.component';

const regionRoutes: Routes = [
  {
    path: 'region',
    // data: {breadcrumb: corrLocalize('regionCap')},
    component: RegionComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: RegionGridComponent
      },
      {
        path: ':id',
        component: RegionDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: RegionDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'region',
            pathMatch: 'full',
            //    data: {breadcrumb: corrLocalize('detailCap')},
            component: RegionDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'country',
            pathMatch: 'full',
            // data: {breadcrumb: corrLocalize('countryCap')},
            component: CountryListForRegionComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'log',
            // data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(regionRoutes)],
  exports: [RouterModule],
  declarations: []
})
export class RegionRoutingModule {}
function corrLocalize(key): any {
  return formatMessage(key, '');
}
