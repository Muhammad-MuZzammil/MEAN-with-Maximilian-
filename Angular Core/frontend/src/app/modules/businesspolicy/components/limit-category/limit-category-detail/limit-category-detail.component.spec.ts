import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitCategoryDetailComponent } from './limit-category-detail.component';

describe('LimitCategoryDetailComponent', () => {
  let component: LimitCategoryDetailComponent;
  let fixture: ComponentFixture<LimitCategoryDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitCategoryDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitCategoryDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
