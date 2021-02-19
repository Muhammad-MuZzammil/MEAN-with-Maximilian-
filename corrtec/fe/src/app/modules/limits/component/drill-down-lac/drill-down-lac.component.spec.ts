import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DrillDownLACComponent } from './drill-down-lac.component';

describe('DrillDownLACComponent', () => {
  let component: DrillDownLACComponent;
  let fixture: ComponentFixture<DrillDownLACComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DrillDownLACComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DrillDownLACComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
