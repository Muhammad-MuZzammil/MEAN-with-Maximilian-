import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ViewAppbeneCommentComponent } from './view-appbene-comment.component';

describe('ViewAppbeneCommentComponent', () => {
  let component: ViewAppbeneCommentComponent;
  let fixture: ComponentFixture<ViewAppbeneCommentComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ViewAppbeneCommentComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ViewAppbeneCommentComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
