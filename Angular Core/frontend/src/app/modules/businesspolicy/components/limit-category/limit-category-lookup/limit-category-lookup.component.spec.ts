import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitCategoryLookupComponent } from './limit-category-lookup.component';

describe('LimitCategoryLookupComponent', () => {
  let component: LimitCategoryLookupComponent;
  let fixture: ComponentFixture<LimitCategoryLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitCategoryLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitCategoryLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
