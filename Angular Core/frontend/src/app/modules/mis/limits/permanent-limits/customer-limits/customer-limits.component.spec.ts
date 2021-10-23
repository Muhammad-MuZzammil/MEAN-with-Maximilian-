import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CustomerLimitsComponent } from './customer-limits.component';

describe('CustomerLimitsComponent', () => {
  let component: CustomerLimitsComponent;
  let fixture: ComponentFixture<CustomerLimitsComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CustomerLimitsComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CustomerLimitsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
