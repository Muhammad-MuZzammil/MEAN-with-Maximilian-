import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RunningprocessGridComponent } from './runningprocess-grid.component';

describe('RunningprocessGridComponent', () => {
  let component: RunningprocessGridComponent;
  let fixture: ComponentFixture<RunningprocessGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [RunningprocessGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RunningprocessGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
