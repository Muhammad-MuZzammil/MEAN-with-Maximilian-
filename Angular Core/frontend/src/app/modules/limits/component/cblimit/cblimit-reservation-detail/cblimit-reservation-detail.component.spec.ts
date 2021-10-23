import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CblimitReservationDetailComponent } from './cblimit-reservation-detail.component';

describe('CblimitReservationDetailComponent', () => {
  let component: CblimitReservationDetailComponent;
  let fixture: ComponentFixture<CblimitReservationDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CblimitReservationDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CblimitReservationDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
