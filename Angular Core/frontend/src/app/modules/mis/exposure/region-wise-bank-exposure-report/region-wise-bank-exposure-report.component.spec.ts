import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RegionWiseBankExposureReportComponent } from './region-wise-bank-exposure-report.component';

describe('RegionWiseBankExposureReportComponent', () => {
  let component: RegionWiseBankExposureReportComponent;
  let fixture: ComponentFixture<RegionWiseBankExposureReportComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [RegionWiseBankExposureReportComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RegionWiseBankExposureReportComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
