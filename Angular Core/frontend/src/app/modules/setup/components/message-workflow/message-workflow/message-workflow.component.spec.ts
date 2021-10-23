import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MessageWorkflowComponent } from './message-workflow.component';

describe('MessageWorkflowComponent', () => {
  let component: MessageWorkflowComponent;
  let fixture: ComponentFixture<MessageWorkflowComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MessageWorkflowComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MessageWorkflowComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
