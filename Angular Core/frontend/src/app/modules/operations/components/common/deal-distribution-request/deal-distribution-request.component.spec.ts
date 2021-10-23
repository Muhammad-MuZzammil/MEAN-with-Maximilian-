import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealDistributionRequestComponent } from './deal-distribution-request.component';

describe('DealDistributionRequestComponent', () => {
  let component: DealDistributionRequestComponent;
  let fixture: ComponentFixture<DealDistributionRequestComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealDistributionRequestComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealDistributionRequestComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
