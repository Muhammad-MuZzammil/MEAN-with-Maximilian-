import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionDetailLookupComponent } from './distribution-detail-lookup.component';

describe('DistributionDetailLookupComponent', () => {
  let component: DistributionDetailLookupComponent;
  let fixture: ComponentFixture<DistributionDetailLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionDetailLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistributionDetailLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
