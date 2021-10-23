import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { FeePriorityComponent } from './fee-priority.component';

describe('FeePriorityComponent', () => {
  let component: FeePriorityComponent;
  let fixture: ComponentFixture<FeePriorityComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ FeePriorityComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(FeePriorityComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
