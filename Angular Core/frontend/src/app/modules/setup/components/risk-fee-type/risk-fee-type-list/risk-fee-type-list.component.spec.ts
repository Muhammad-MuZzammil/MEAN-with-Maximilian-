import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskFeeTypeListComponent } from './risk-fee-type-list.component';

describe('RiskFeeTypeListComponent', () => {
  let component: RiskFeeTypeListComponent;
  let fixture: ComponentFixture<RiskFeeTypeListComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskFeeTypeListComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskFeeTypeListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
