import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ParticipationBoughtAmmendmentDetailContainerComponent } from './participation-bought-ammendment-detail-container.component';

describe('ParticipationBoughtAmmendmentDetailContainerComponent', () => {
  let component: ParticipationBoughtAmmendmentDetailContainerComponent;
  let fixture: ComponentFixture<
    ParticipationBoughtAmmendmentDetailContainerComponent
  >;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ParticipationBoughtAmmendmentDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      ParticipationBoughtAmmendmentDetailContainerComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
