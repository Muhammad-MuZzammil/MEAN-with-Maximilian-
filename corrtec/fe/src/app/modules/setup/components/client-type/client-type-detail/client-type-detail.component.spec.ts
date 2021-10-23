import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientTypeDetailComponent } from './client-type-detail.component';


describe('ClientTypeDetailComponent', () => {
  let component: ClientTypeDetailComponent;
  let fixture: ComponentFixture<ClientTypeDetailComponent>;

  beforeEach(async(() => {
    // TestBed.configureTestingModule({
    //   declarations: [ CountryDetailComponent,DetailNavigationComponent ],
    //   imports:[FormsModule ,DxDataGridModule,DxTextBoxModule,DxValidatorModule, DxValidatorModule,
    //     DxNumberBoxModule,HttpClientTestingModule],
    //   providers:[DataService,appStoreProviders]
    // })
    // .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ClientTypeDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
