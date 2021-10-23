import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardCommentComponent } from './standard-comment.component';

describe('StandardCommentComponent', () => {
  let component: StandardCommentComponent;
  let fixture: ComponentFixture<StandardCommentComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardCommentComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardCommentComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
