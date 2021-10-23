import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { InsertCommentPopupComponent } from './insert-comment-popup.component';

describe('InsertCommentPopupComponent', () => {
  let component: InsertCommentPopupComponent;
  let fixture: ComponentFixture<InsertCommentPopupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [InsertCommentPopupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(InsertCommentPopupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
