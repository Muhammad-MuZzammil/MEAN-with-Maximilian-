import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskRatingTierGridComponent } from './riskratingtier-grid.component';

describe('RiskRatingTierGridComponent', () => {
  let component: RiskRatingTierGridComponent;
  let fixture: ComponentFixture<RiskRatingTierGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskRatingTierGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskRatingTierGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
