import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskRatingTierDetailComponent } from './riskratingtier-detail.component';

describe('LgdDetailComponent', () => {
  let component: RiskRatingTierDetailComponent;
  let fixture: ComponentFixture<RiskRatingTierDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskRatingTierDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskRatingTierDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
