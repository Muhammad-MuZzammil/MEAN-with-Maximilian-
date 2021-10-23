import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskFeeTypeComponent } from './risk-fee-type.component';

describe('RiskFeeTypeComponent', () => {
  let component: RiskFeeTypeComponent;
  let fixture: ComponentFixture<RiskFeeTypeComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskFeeTypeComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskFeeTypeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
