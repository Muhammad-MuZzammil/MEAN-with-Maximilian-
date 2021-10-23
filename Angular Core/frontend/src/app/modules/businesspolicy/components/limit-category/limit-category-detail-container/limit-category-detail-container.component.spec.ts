import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitCategoryDetailContainerComponent } from './limit-category-detail-container.component';

describe('LimitCategoryDetailContainerComponent', () => {
  let component: LimitCategoryDetailContainerComponent;
  let fixture: ComponentFixture<LimitCategoryDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitCategoryDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitCategoryDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
