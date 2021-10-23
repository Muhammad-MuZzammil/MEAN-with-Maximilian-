import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SmallAmountFacilityLimitDetailComponent } from './small-amount-facility-limit-detail.component';

describe('SmallAmountFacilityLimitDetailComponent', () => {
  let component: SmallAmountFacilityLimitDetailComponent;
  let fixture: ComponentFixture<SmallAmountFacilityLimitDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SmallAmountFacilityLimitDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SmallAmountFacilityLimitDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
