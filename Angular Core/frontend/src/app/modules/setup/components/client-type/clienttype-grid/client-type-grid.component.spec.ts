import { async, ComponentFixture, TestBed, inject } from '@angular/core/testing';

import { DataService } from '../../../../../appstore/data.service';
import { DxDataGridModule} from 'devextreme-angular';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { appStoreProviders } from '../../../../../appstore/app.store';
import { ClientTypeGridComponent } from './client-type-grid.component';




describe('ClientTypeGridComponent', () => {
  let component: ClientTypeGridComponent;
  let fixture: ComponentFixture<ClientTypeGridComponent>;
  let dataService;
  // let spy: jasmine.Spy;
  
  
 

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ClientTypeGridComponent ],
      imports: [DxDataGridModule, HttpClientTestingModule],
      providers: [DataService, appStoreProviders]
    })
    .compileComponents();
  }));


  beforeEach(() => {
    fixture = TestBed.createComponent(ClientTypeGridComponent);
    dataService = fixture.debugElement.injector.get(DataService);    
    component = fixture.componentInstance;
    fixture.detectChanges();
    /* spy = spyOn(dataService,'getAll')
    .and.returnValue(Promise.resolve(dummyCountries)); */
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });


  

});
