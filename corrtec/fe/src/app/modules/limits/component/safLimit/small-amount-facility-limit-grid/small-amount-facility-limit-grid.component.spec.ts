import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SmallAmountFacilityLimitGridComponent } from './small-amount-facility-limit-grid.component';

describe('SmallAmountFacilityLimitGridComponent', () => {
  let component: SmallAmountFacilityLimitGridComponent;
  let fixture: ComponentFixture<SmallAmountFacilityLimitGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SmallAmountFacilityLimitGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SmallAmountFacilityLimitGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
