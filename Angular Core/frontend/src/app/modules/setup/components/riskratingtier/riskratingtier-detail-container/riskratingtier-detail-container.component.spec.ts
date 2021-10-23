import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskRatingTierDetailContainerComponent } from './riskratingtier-detail-container.component';

describe('RiskRatingTierDetailContainerComponent', () => {
  let component: RiskRatingTierDetailContainerComponent;
  let fixture: ComponentFixture<RiskRatingTierDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskRatingTierDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskRatingTierDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
