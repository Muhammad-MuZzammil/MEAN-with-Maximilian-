import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SmallAmountFacilityLimitComponent } from './small-amount-facility-limit.component';

describe('SmallAmountFacilityLimitComponent', () => {
  let component: SmallAmountFacilityLimitComponent;
  let fixture: ComponentFixture<SmallAmountFacilityLimitComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SmallAmountFacilityLimitComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SmallAmountFacilityLimitComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
