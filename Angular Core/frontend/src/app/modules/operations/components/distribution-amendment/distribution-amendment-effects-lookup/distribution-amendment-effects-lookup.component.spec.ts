import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionAmendmentEffectsLookupComponent } from './distribution-amendment-effects-lookup.component';

describe('DistributionAmendmentEffectsLookupComponent', () => {
  let component: DistributionAmendmentEffectsLookupComponent;
  let fixture: ComponentFixture<DistributionAmendmentEffectsLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionAmendmentEffectsLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      DistributionAmendmentEffectsLookupComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
