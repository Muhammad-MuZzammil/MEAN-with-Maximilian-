import { NgModule, ComponentFactoryResolver } from '@angular/core';
import { Routes, RouterModule, Router, ActivatedRoute } from '@angular/router';
import { CountryComponent } from './country/country.component';
import { CountryGridComponent } from './country-grid/country-grid.component';
import { CountryDetailContainerComponent } from './country-detail-container/country-detail-container.component';
import { CountryDetailComponent } from './country-detail/country-detail.component';
import { AuthGuard } from 'app/guards/auth.guard';
import { CanDeactivateGuard } from '../../../../guards/can-deactivate.guard';
import { CurrencyListComponent } from '../currency/currency-list/currency-list.component';
import { SetupLogComponent } from '../log/setup-log/setup-log.component';
import { RegionListComponent } from '../region/region-list/region-list.component';
import { CityPlaceListComponent } from '../city-place/city-place-list/city-place-list.component';
import { formatMessage } from 'devextreme/localization';
import { NgRedux } from '@angular-redux/store';
import { CommonActions } from 'app/appstore/common/common.actions';
import { CountryActions } from 'app/appstore/setup/country/country.actions';
import { DialogService } from 'app/modules/common/services/dialog.service';

const Routes: Routes = [
  {
    path: 'country',
    // data: {breadcrumb: corrLocalize('countryCap')},
    component: CountryComponent,
    canActivate: [AuthGuard],
    children: [
      {
        path: '',
        pathMatch: 'full',
        component: CountryGridComponent
      },
      // {
      //   path: 'new',
      //   redirectTo: ':id',
      //   pathMatch: 'full'
      // },
      {
        path: ':id',
        component: CountryDetailContainerComponent,
        canActivateChild: [AuthGuard],
        children: [
          {
            path: '',
            pathMatch: 'full',
            //  data: {breadcrumb: corrLocalize('detailCap')},

            component: CountryDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'country',
            pathMatch: 'full',
            // loadChildren: './country-detail/country-detail.component#CountryDetailComponent',
            component: CountryDetailComponent,
            canDeactivate: [CanDeactivateGuard]
          },
          {
            path: 'region',
            // data: {breadcrumb: corrLocalize('regionCap')},
            //   loadChildren: '../region/region-list/region-list.component#RegionListComponent',
            //  data: { preload: false }
            component: RegionListComponent
          },
          {
            path: 'currency',
            //  data: {breadcrumb: corrLocalize('currencyCap')},
            // loadChildren: '../currency/currency-list/currency-list.component#CurrencyListComponent' ,
            //data: { preload: false }
            component: CurrencyListComponent
          },
          {
            path: 'cityplace',
            // data: {breadcrumb: corrLocalize('cityplaceCap')},
            component: CityPlaceListComponent
          },
          {
            path: 'log',
            //  data: {breadcrumb: corrLocalize('logCap')},
            component: SetupLogComponent
          }
        ]
      }
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(Routes)],
  exports: [RouterModule],
  declarations: []
})
export class CountryRoutingModule {
  constructor(
    public store: NgRedux<any>,
    public commonActions: CommonActions,
    componentFactoryResolver: ComponentFactoryResolver,
    public router: Router,
    public route: ActivatedRoute,
    public countryActions: CountryActions,
    public dialogService: DialogService
  ) {}
}

function corrLocalize(key): any {
  return formatMessage(key, '');
}
