import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CollateralDetailContainerComponent } from './collateral-detail-container.component';

describe('CollateralDetailContainerComponent', () => {
  let component: CollateralDetailContainerComponent;
  let fixture: ComponentFixture<CollateralDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CollateralDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CollateralDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
