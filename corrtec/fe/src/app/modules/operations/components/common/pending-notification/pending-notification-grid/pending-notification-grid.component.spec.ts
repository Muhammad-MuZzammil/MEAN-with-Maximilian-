import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PendingNotificationGridComponent } from './pending-notification-grid.component';

describe('PendingNotificationGridComponent', () => {
  let component: PendingNotificationGridComponent;
  let fixture: ComponentFixture<PendingNotificationGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PendingNotificationGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PendingNotificationGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
