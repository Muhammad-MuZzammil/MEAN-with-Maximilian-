import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionTranscationDetailComponent } from './distribution-transcation-detail.component';

describe('DistributionTranscationDetailComponent', () => {
  let component: DistributionTranscationDetailComponent;
  let fixture: ComponentFixture<DistributionTranscationDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionTranscationDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistributionTranscationDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
