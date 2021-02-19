import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitHierarchyComponent } from './limit-hierarchy.component';

describe('LimitHierarchyComponent', () => {
  let component: LimitHierarchyComponent;
  let fixture: ComponentFixture<LimitHierarchyComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitHierarchyComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitHierarchyComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
