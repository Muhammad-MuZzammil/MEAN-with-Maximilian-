import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskFeeTypeDetailContainerComponent } from './risk-fee-type-detail-container.component';

describe('RiskFeeTypeDetailContainerComponent', () => {
  let component: RiskFeeTypeDetailContainerComponent;
  let fixture: ComponentFixture<RiskFeeTypeDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskFeeTypeDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskFeeTypeDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
