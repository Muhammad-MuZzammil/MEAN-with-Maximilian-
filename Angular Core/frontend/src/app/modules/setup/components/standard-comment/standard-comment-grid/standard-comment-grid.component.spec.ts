import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardCommentGridComponent } from './standard-comment-grid.component';

describe('StandardCommentGridComponent', () => {
  let component: StandardCommentGridComponent;
  let fixture: ComponentFixture<StandardCommentGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardCommentGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardCommentGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
