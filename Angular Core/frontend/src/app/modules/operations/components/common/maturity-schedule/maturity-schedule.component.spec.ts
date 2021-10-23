import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MaturityScheduleComponent } from './maturity-schedule.component';

describe('MaturityScheduleComponent', () => {
  let component: MaturityScheduleComponent;
  let fixture: ComponentFixture<MaturityScheduleComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MaturityScheduleComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MaturityScheduleComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
