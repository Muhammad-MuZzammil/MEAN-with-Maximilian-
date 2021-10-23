import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ScheduleProcessLookupComponent } from './schedule-process-lookup.component';

describe('ScheduleProcessLookupComponent', () => {
  let component: ScheduleProcessLookupComponent;
  let fixture: ComponentFixture<ScheduleProcessLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ScheduleProcessLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ScheduleProcessLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
