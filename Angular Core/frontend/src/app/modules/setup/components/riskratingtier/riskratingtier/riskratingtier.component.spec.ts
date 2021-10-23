import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RiskRatingTierComponent } from './riskratingtier.component';

describe('RiskRatingTierComponent', () => {
  let component: RiskRatingTierComponent;
  let fixture: ComponentFixture<RiskRatingTierComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RiskRatingTierComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RiskRatingTierComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
