import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardCommentDetailContainerComponent } from './standard-comment-detail-container.component';

describe('StandardCommentDetailContainerComponent', () => {
  let component: StandardCommentDetailContainerComponent;
  let fixture: ComponentFixture<StandardCommentDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardCommentDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardCommentDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
