import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitDetailGridComponent } from './limit-detail-grid.component';

describe('LimitDetailGridComponent', () => {
  let component: LimitDetailGridComponent;
  let fixture: ComponentFixture<LimitDetailGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitDetailGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitDetailGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
