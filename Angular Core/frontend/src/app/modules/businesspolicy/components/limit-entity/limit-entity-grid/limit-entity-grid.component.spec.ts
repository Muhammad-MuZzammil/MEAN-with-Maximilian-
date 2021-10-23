import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitEntityGridComponent } from './limit-entity-grid.component';

describe('LimitEntityGridComponent', () => {
  let component: LimitEntityGridComponent;
  let fixture: ComponentFixture<LimitEntityGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimitEntityGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitEntityGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
