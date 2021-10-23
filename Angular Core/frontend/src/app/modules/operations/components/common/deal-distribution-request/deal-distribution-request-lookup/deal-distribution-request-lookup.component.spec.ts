import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealDistributionRequestLookupComponent } from './deal-distribution-request-lookup.component';

describe('DealDistributionRequestLookupComponent', () => {
  let component: DealDistributionRequestLookupComponent;
  let fixture: ComponentFixture<DealDistributionRequestLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealDistributionRequestLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealDistributionRequestLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
