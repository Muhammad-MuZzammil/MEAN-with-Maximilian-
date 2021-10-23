import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TransCollateralDetailComponent } from './trans-collateral-detail.component';

describe('TransCollateralDetailComponent', () => {
  let component: TransCollateralDetailComponent;
  let fixture: ComponentFixture<TransCollateralDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TransCollateralDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TransCollateralDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
