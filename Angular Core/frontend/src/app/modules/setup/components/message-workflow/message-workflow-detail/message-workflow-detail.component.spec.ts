import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MessageWorkflowDetailComponent } from './message-workflow-detail.component';

describe('MessageWorkflowDetailComponent', () => {
  let component: MessageWorkflowDetailComponent;
  let fixture: ComponentFixture<MessageWorkflowDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MessageWorkflowDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MessageWorkflowDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
