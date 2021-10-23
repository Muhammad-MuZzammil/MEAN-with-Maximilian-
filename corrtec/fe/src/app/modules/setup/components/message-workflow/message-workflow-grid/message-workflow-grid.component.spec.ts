import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { MessageWorkflowGridComponent } from './message-workflow-grid.component';

describe('MessageWorkflowGridComponent', () => {
  let component: MessageWorkflowGridComponent;
  let fixture: ComponentFixture<MessageWorkflowGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [MessageWorkflowGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(MessageWorkflowGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
