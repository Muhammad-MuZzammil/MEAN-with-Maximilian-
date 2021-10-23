import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { GlobalSearchGridComponent } from './global-search-grid.component';

describe('GlobalSearchGridComponent', () => {
  let component: GlobalSearchGridComponent;
  let fixture: ComponentFixture<GlobalSearchGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [GlobalSearchGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(GlobalSearchGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
