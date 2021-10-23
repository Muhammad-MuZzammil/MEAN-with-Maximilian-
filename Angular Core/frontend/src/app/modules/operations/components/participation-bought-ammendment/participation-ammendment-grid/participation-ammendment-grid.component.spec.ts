import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ParticipationBoughtAmmendmentGridComponent } from './participation-ammendment-grid.component';

describe('ParticipationBoughtAmmendmentGridComponent', () => {
  let component: ParticipationBoughtAmmendmentGridComponent;
  let fixture: ComponentFixture<ParticipationBoughtAmmendmentGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ParticipationBoughtAmmendmentGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      ParticipationBoughtAmmendmentGridComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
