import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SmallAmountFacilityLimitDetailContainerComponent } from './small-amount-facility-limit-detail-container.component';

describe('SmallAmountFacilityLimitDetailContainerComponent', () => {
  let component: SmallAmountFacilityLimitDetailContainerComponent;
  let fixture: ComponentFixture<SmallAmountFacilityLimitDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SmallAmountFacilityLimitDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      SmallAmountFacilityLimitDetailContainerComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
