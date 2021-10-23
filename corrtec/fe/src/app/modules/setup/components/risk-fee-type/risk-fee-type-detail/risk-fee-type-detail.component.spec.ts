import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskFeeTypeDetailComponent } from './risk-fee-type-detail.component';

describe('RiskFeeTypeDetailComponent', () => {
  let component: RiskFeeTypeDetailComponent;
  let fixture: ComponentFixture<RiskFeeTypeDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskFeeTypeDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskFeeTypeDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
