import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MessageInboxGridComponent } from './message-inbox-grid.component';

describe('MessageInboxGridComponent', () => {
  let component: MessageInboxGridComponent;
  let fixture: ComponentFixture<MessageInboxGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MessageInboxGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MessageInboxGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
