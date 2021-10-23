import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CtrylimitReservationDetailComponent } from './ctrylimit-reservation-detail.component';

describe('CtrylimitReservationDetailComponent', () => {
  let component: CtrylimitReservationDetailComponent;
  let fixture: ComponentFixture<CtrylimitReservationDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CtrylimitReservationDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CtrylimitReservationDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
