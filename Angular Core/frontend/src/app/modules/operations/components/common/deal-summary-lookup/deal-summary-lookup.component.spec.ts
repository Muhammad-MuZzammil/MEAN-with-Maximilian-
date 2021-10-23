import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealSummaryLookupComponent } from './deal-summary-lookup.component';

describe('DealSummaryLookupComponent', () => {
  let component: DealSummaryLookupComponent;
  let fixture: ComponentFixture<DealSummaryLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealSummaryLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealSummaryLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
