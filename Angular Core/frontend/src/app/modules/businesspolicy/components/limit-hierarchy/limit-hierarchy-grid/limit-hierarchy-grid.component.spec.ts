import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitHierarchyGridComponent } from './limit-hierarchy-grid.component';

describe('LimitHierarchyGridComponent', () => {
  let component: LimitHierarchyGridComponent;
  let fixture: ComponentFixture<LimitHierarchyGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitHierarchyGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitHierarchyGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
