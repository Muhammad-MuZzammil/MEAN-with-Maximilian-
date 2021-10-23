import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionMisDetailComponent } from './distribution-mis-detail.component';

describe('DistributionMisDetailComponent', () => {
  let component: DistributionMisDetailComponent;
  let fixture: ComponentFixture<DistributionMisDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionMisDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistributionMisDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
