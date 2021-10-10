import { AppRoutingModule } from './app-routing.module';
// import {BrowserModule} from '@angular/platform-browser';
import { NgModule, LOCALE_ID, Inject } from '@angular/core';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
//import { HttpModule } from '@angular/http';
import { HttpClientModule } from '@angular/common/http';
import { NgRedux, NgReduxModule } from '@angular-redux/store';

import { CorrOperationsModule } from './modules/operations/operations.module';
import { CorrCommonModule } from './modules/common/common.module';
import { CorrMISModule } from './modules/mis/mis.module';

import { appStoreProviders, AppStore } from './appstore/app.store';
import { BrowserAnimationsModule } from '@angular/platform-browser/animations';

import { OverlayContainer } from '@angular/cdk/overlay';
import thunk from 'redux-thunk';

// import { AngularFontAwesomeModule } from 'angular-font-awesome';

import * as Redux from 'redux';
import { AppStateRedux } from './appstore/app.state';

import { LoginComponent } from './modules/security/components/login/login.component';
import { WelcomeComponent } from './welcome/welcome.component';
import { httpInterceptorProviders } from './modules/security/components/jwt/JwtAuthInterceptor';

import { CorrriskHomeComponent } from './welcome/corrrisk-home/corrrisk-home.component';
import { MatIconModule } from '@angular/material/icon';
import { DxAccordionModule, DxLoadPanelModule } from 'devextreme-angular';
import { BrowserModule } from '@angular/platform-browser';
import { AppComponent } from './app.component';
import { DevExtremeModule } from './ngModules/devextreme/devextreme.module';
import { HttpModule } from '@angular/http';
import { CorrGlobalSearchModule } from './modules/global-search/global-search.module';
import rootReducer from './appstore/app.reducer';
import { LimitAvailabilityCheckModule } from './modules/limits/component/limitAvailabilityCheck/limit-availability-check.module';

@NgModule({
  declarations: [
    AppComponent,
    LoginComponent,
    WelcomeComponent,
    CorrriskHomeComponent
  ],
  imports: [
    BrowserModule,
    BrowserAnimationsModule,
    MatIconModule,
    DxAccordionModule,

    FormsModule,
    ReactiveFormsModule,
    HttpModule,
    HttpClientModule,
    AppRoutingModule,
    DxLoadPanelModule,
    DevExtremeModule,
    //    AngularFontAwesomeModule,

    //  CorrSetupModule,
    //    CorrSecurityModule,
    //    CorrLimitModule,
    //    CorrBusinessPolicyModule,
    //  CorrOperationsModule,
    CorrGlobalSearchModule,

    CorrCommonModule,
    CorrMISModule,
    NgReduxModule
  ],
  providers: [
    httpInterceptorProviders,
    appStoreProviders,
    {
      provide: LOCALE_ID,
      useValue: window.navigator.languages[0]
        ? window.navigator.languages[0]
        : 'en-US'
    }
  ],
  bootstrap: [AppComponent]
})
export class AppModule {
  constructor(
    ngRedux: NgRedux<any>,
    @Inject(AppStore) public store: Redux.Store<AppStateRedux>,
    overlayContainer: OverlayContainer
  ) {
    overlayContainer.getContainerElement().classList.add('unicorn-dark-theme');
    ngRedux.configureStore(rootReducer, {}, [thunk], []);
  }
}
