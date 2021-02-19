import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CityPlaceSimpleFormComponent } from './city-place-simple-form.component';

describe('CityPlaceSimpleFormComponent', () => {
  let component: CityPlaceSimpleFormComponent;
  let fixture: ComponentFixture<CityPlaceSimpleFormComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CityPlaceSimpleFormComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CityPlaceSimpleFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
