import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CityPlaceListComponent } from './city-place-list.component';

describe('CityPlaceListComponent', () => {
  let component: CityPlaceListComponent;
  let fixture: ComponentFixture<CityPlaceListComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CityPlaceListComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CityPlaceListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
