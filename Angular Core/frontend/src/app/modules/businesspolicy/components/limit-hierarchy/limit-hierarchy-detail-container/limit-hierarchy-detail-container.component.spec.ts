import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitHierarchyDetailContainerComponent } from './limit-hierarchy-detail-container.component';

describe('LimitHierarchyDetailContainerComponent', () => {
  let component: LimitHierarchyDetailContainerComponent;
  let fixture: ComponentFixture<LimitHierarchyDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitHierarchyDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitHierarchyDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
