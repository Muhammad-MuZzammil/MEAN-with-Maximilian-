import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ParticipationBoughtAmmendmentLookupComponent } from './participation-bought-ammendment-lookup.component';

describe('ParticipationBoughtAmmendmentLookupComponent', () => {
  let component: ParticipationBoughtAmmendmentLookupComponent;
  let fixture: ComponentFixture<ParticipationBoughtAmmendmentLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ParticipationBoughtAmmendmentLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      ParticipationBoughtAmmendmentLookupComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
