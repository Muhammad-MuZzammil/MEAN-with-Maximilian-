import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ScheduleDetailContainerComponent } from './schedule-detail-container.component';

describe('ScheduleDetailContainerComponent', () => {
  let component: ScheduleDetailContainerComponent;
  let fixture: ComponentFixture<ScheduleDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ScheduleDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ScheduleDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
