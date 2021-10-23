import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { FailedEmailInboxComponent } from './failed-email-inbox.component';

describe('FailedEmailInboxComponent', () => {
  let component: FailedEmailInboxComponent;
  let fixture: ComponentFixture<FailedEmailInboxComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [FailedEmailInboxComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(FailedEmailInboxComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
