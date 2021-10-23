import { async, ComponentFixture, TestBed, inject } from '@angular/core/testing';
import { CountryGridComponent } from './country-grid.component';
import { DataService } from '../../../../../appstore/data.service';
import { DxDataGridModule} from 'devextreme-angular';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { appStoreProviders } from '../../../../../appstore/app.store';




describe('CountryGridComponent', () => {
  let component: CountryGridComponent;
  let fixture: ComponentFixture<CountryGridComponent>;
  let dataService;
  // let spy: jasmine.Spy;
  
  
 

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CountryGridComponent ],
      imports: [DxDataGridModule, HttpClientTestingModule],
      providers: [DataService, appStoreProviders]
    })
    .compileComponents();
  }));


  beforeEach(() => {
    fixture = TestBed.createComponent(CountryGridComponent);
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
