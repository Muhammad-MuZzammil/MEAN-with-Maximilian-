import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionMisComponent } from './distribution-mis.component';

describe('DistributionMisComponent', () => {
  let component: DistributionMisComponent;
  let fixture: ComponentFixture<DistributionMisComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionMisComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistributionMisComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
