import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskFeeTypeGridComponent } from './risk-fee-type-grid.component';

describe('RiskFeeTypeGridComponent', () => {
  let component: RiskFeeTypeGridComponent;
  let fixture: ComponentFixture<RiskFeeTypeGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskFeeTypeGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskFeeTypeGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
