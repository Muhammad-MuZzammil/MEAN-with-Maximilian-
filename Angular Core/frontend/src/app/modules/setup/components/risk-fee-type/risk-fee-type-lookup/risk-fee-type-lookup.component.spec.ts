import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskFeeTypeLookupComponent } from './risk-fee-type-lookup.component';

describe('RiskFeeTypeLookupComponent', () => {
  let component: RiskFeeTypeLookupComponent;
  let fixture: ComponentFixture<RiskFeeTypeLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskFeeTypeLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskFeeTypeLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
