import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MessageWorkflowDetailContainerComponent } from './message-workflow-detail-container.component';

describe('MessageWorkflowDetailContainerComponent', () => {
  let component: MessageWorkflowDetailContainerComponent;
  let fixture: ComponentFixture<MessageWorkflowDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MessageWorkflowDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MessageWorkflowDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
