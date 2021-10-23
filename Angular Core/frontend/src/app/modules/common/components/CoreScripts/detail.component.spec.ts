import { async, ComponentFixture, TestBed, fakeAsync } from '@angular/core/testing';

import { DetailComponent } from './detail.component';

import { appStoreProviders } from '../../../../appstore/app.store';
// import { DataService } from '../../../../data.service';
import { HttpClientTestingModule } from '@angular/common/http/testing';
// import { DataServiceStub } from '../../../../data.service.stub';
import { of } from 'rxjs';
import { Country } from 'app/modules/setup/components/country/country';

fdescribe('DetailComponent', () => {
  let component: DetailComponent<Country>;
  let fixture: ComponentFixture<DetailComponent<Country>>;
  // let dataStub;

 
  
  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DetailComponent ],
      imports: [HttpClientTestingModule],
    }).overrideComponent(DetailComponent, {
        set: {
          providers: [appStoreProviders,
           
          ]
        }
      })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DetailComponent);
    component = fixture.componentInstance;
    // dataStub = fixture.debugElement.injector.get(DataService);
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });

  /* it('should get detail', fakeAsync(() => {
   
  const spy = spyOn(dataStub, 'getDetail').and.returnValue( 
    of(dummyCountries[0])
  );
  component.getDetail();
  fixture.detectChanges();
  expect(component.gDetailDS).toEqual(dummyCountries[0]);
  expect(spy.calls.any()).toEqual(true);
})); */
});
