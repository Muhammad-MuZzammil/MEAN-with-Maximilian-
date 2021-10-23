import { async, ComponentFixture, TestBed, fakeAsync } from '@angular/core/testing';

import { GridComponent } from './grid.component';
import { appStoreProviders } from '../../../../appstore/app.store';
import { HttpClientTestingModule } from '@angular/common/http/testing';
// import { DataService } from '../../../../data.service';
import { DxDataGridModule } from 'devextreme-angular';

// import { DataServiceStub } from '../../../../data.service.stub';
import { Observable, of } from 'rxjs';
import { DetailComponent } from './detail.component';
import { Country } from 'app/modules/setup/components/country/country';

describe('GridComponent', () => {
  // let component: GridComponent;
  // let detailComponent: DetailComponent<Country>;
  // let fixture: ComponentFixture<GridComponent>;
  // let detailFixture: ComponentFixture<DetailComponent<Country>>;
  // let dataStub;
  // let detailDataStub;

  const dummyCountries: Country[] = [
    // new Country(1, 'PK', 'Pakistan', 'Entered', 10),
    // new Country(2, 'FR', 'France', 'Verified', 30)
  ];

  
  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ GridComponent, DetailComponent ],
      imports: [HttpClientTestingModule, DxDataGridModule],
      providers: [appStoreProviders]
      }).overrideComponent(GridComponent, {
        set: {
          providers: [
            // { provide: DataService, useClass: DataServiceStub },
          ]
        }
      }).overrideComponent(DetailComponent, {
        set: {
          providers: [
            // { provide: DataService, useClass: DataServiceStub },
          ]
        }
      }).compileComponents();
  }));

  beforeEach(() => {
    // fixture = TestBed.createComponent(GridComponent);
    // component = fixture.componentInstance;
    // dataStub = fixture.debugElement.injector.get(DataService);
    // fixture.detectChanges();
  });

  it('should create component', () => {
    // expect(component).toBeTruthy();
  });

  it('should get grid', () => {
    // component.getGrid();
    // expect(component.isShowGrid).toBeTruthy()
    
  });

  
  it('should resolve test data', fakeAsync(() => {
    // const spy = spyOn(dataStub, 'getAll').and.returnValue( 
    //  of(dummyCountries)
    // );
    // component.getGrid();
    // fixture.detectChanges();
    // expect(component.gridDS).toEqual(dummyCountries);
    // expect(spy.calls.any()).toEqual(true);
  }));

});
