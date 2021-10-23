import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardCommentDetailComponent } from './standard-comment-detail.component';

describe('StandardCommentDetailComponent', () => {
  let component: StandardCommentDetailComponent;
  let fixture: ComponentFixture<StandardCommentDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardCommentDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardCommentDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
