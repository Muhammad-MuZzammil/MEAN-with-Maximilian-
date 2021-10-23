import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ParticipationBoughtAmmendmentDetailComponent } from './participation-bought-ammendment-detail.component';

describe('ParticipationBoughtAmmendmentDetailComponent', () => {
  let component: ParticipationBoughtAmmendmentDetailComponent;
  let fixture: ComponentFixture<ParticipationBoughtAmmendmentDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ParticipationBoughtAmmendmentDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      ParticipationBoughtAmmendmentDetailComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
