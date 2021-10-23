import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TransCollateralReadonlyComponent } from './trans-collateral-readonly.component';

describe('TransCollateralReadonlyComponent', () => {
  let component: TransCollateralReadonlyComponent;
  let fixture: ComponentFixture<TransCollateralReadonlyComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TransCollateralReadonlyComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TransCollateralReadonlyComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
