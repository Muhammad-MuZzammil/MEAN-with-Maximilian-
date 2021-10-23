import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionAmendmentDetailLookupComponent } from './distribution-amendment-detail-lookup.component';

describe('DistributionAmendmentDetailLookupComponent', () => {
  let component: DistributionAmendmentDetailLookupComponent;
  let fixture: ComponentFixture<DistributionAmendmentDetailLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionAmendmentDetailLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      DistributionAmendmentDetailLookupComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
