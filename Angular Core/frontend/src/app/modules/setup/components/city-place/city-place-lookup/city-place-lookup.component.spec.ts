import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CityPlaceLookupComponent } from './city-place-lookup.component';

describe('CityPlaceLookupComponent', () => {
  let component: CityPlaceLookupComponent;
  let fixture: ComponentFixture<CityPlaceLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CityPlaceLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CityPlaceLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
