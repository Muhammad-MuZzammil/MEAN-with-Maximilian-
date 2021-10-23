import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CollateralGridComponent } from './collateral-grid.component';

describe('CollateralGridComponent', () => {
  let component: CollateralGridComponent;
  let fixture: ComponentFixture<CollateralGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CollateralGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CollateralGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
