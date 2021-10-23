import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ParticipationBoughtAmmendmentDetailLookupComponent } from './participation-bought-ammendment-detail-lookup.component';

describe('ParticipationBoughtAmmendmentDetailLookupComponent', () => {
  let component: ParticipationBoughtAmmendmentDetailLookupComponent;
  let fixture: ComponentFixture<
    ParticipationBoughtAmmendmentDetailLookupComponent
  >;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ParticipationBoughtAmmendmentDetailLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      ParticipationBoughtAmmendmentDetailLookupComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
