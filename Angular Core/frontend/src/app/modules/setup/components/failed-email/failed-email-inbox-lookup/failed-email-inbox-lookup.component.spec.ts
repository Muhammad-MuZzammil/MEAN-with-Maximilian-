import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { FailedEmailInboxLookupComponent } from './failed-email-inbox-lookup.component';

describe('FailedEmailInboxLookupComponent', () => {
  let component: FailedEmailInboxLookupComponent;
  let fixture: ComponentFixture<FailedEmailInboxLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [FailedEmailInboxLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(FailedEmailInboxLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
