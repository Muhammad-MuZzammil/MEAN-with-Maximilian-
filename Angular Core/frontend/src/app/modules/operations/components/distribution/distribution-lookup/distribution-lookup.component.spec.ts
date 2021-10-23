import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionLookupComponent } from './distribution-lookup.component';

describe('DistributionLookupComponent', () => {
  let component: DistributionLookupComponent;
  let fixture: ComponentFixture<DistributionLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistributionLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
