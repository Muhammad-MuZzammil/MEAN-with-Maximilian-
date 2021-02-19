import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MessageInboxLookupComponent } from './message-inbox-lookup.component';

describe('MessageInboxLookupComponent', () => {
  let component: MessageInboxLookupComponent;
  let fixture: ComponentFixture<MessageInboxLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MessageInboxLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MessageInboxLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
