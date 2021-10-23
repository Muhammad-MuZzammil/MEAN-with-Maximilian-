import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ExcessApprovalRequestComponent } from './excess-approval-request.component';

describe('ExcessApprovalRequestComponent', () => {
  let component: ExcessApprovalRequestComponent;
  let fixture: ComponentFixture<ExcessApprovalRequestComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ExcessApprovalRequestComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ExcessApprovalRequestComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
