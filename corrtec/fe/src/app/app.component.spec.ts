import { TestBed, async, getTestBed } from '@angular/core/testing';

import { MenuComponent } from './modules/common/components/Menu/menu/menu.component';
import { CommonModule } from '@angular/common';
import { RouterTestingModule } from '@angular/router/testing';
import { DxMenuModule } from 'devextreme-angular';
import { Store } from 'redux';
import { AppService } from './app.service';
import { AppStateRedux } from './appstore/app.state';

import * as Redux from 'redux';

import { Observable } from 'rxjs';
import { appStoreProviders } from './appstore/app.store';
import { AppComponent } from './app.component';



const dummyMenu = [
  { login: 'cironunes' }
];

class FakeGithubApiSerivce {
  getUsers() {
    return dummyMenu;
  }
}


describe('AppComponent', () => {

  let injector;
  let service: AppService;
  // let appStore: Redux.Store<AppStateRedux>;



  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [
        MenuComponent,
        AppComponent
      ],
      imports: [
        CommonModule,
        RouterTestingModule,
        DxMenuModule
      ],
      providers: [appStoreProviders, { provide: AppService, useClass: FakeGithubApiSerivce }]
    }).compileComponents();


    injector = getTestBed();
    service = injector.get(AppService);
    // appStore = injector.get(Redux.Store<AppStateRedux>);

  }));

  describe('', () => {
  it('should create the app', async(() => {
    const fixture = TestBed.createComponent(AppComponent);
    const app = fixture.debugElement.componentInstance;
    expect(app).toBeTruthy();
  }));

  it(`should have as title 'CorrRisk'`, async(() => {
    const fixture = TestBed.createComponent(AppComponent);
    const app = fixture.debugElement.componentInstance;
    expect(app.title).toEqual('CorrRisk');
  }));

  it('should render title in a h1 tag', async(() => {
    const fixture = TestBed.createComponent(AppComponent);
    // fixture.detectChanges();
    const compiled = fixture.debugElement.nativeElement;
    expect(compiled.querySelector('h2').textContent).toEqual('CorrRisk - Risk Management System');
  }));

  });

});
