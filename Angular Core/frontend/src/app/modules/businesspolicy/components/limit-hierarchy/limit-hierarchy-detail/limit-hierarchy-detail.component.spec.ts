import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitHierarchyDetailComponent } from './limit-hierarchy-detail.component';

describe('LimitHierarchyDetailComponent', () => {
  let component: LimitHierarchyDetailComponent;
  let fixture: ComponentFixture<LimitHierarchyDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitHierarchyDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitHierarchyDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
