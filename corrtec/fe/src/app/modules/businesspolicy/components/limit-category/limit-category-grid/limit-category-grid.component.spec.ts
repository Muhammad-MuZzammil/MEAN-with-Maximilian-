import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitCategoryGridComponent } from './limit-category-grid.component';

describe('LimitCategoryGridComponent', () => {
  let component: LimitCategoryGridComponent;
  let fixture: ComponentFixture<LimitCategoryGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitCategoryGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitCategoryGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
