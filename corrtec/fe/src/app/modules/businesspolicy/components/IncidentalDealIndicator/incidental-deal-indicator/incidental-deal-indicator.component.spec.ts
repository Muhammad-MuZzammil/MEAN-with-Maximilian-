import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { IncidentalDealIndicatorComponent } from './incidental-deal-indicator.component';

describe('IncidentalDealIndicatorComponent', () => {
  let component: IncidentalDealIndicatorComponent;
  let fixture: ComponentFixture<IncidentalDealIndicatorComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [IncidentalDealIndicatorComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(IncidentalDealIndicatorComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
