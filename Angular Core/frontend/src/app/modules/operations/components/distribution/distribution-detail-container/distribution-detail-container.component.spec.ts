import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DistributionDetailContainerComponent } from './distribution-detail-container.component';

describe('DistributionDetailContainerComponent', () => {
  let component: DistributionDetailContainerComponent;
  let fixture: ComponentFixture<DistributionDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DistributionDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DistributionDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
