import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { FailedEmailInboxGridComponent } from './failed-email-inbox-grid.component';

describe('FailedEmailInboxGridComponent', () => {
  let component: FailedEmailInboxGridComponent;
  let fixture: ComponentFixture<FailedEmailInboxGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [FailedEmailInboxGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(FailedEmailInboxGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
