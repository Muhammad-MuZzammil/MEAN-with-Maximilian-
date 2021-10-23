import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UserGeneratedReportsComponent } from './user-generated-reports.component';

describe('UserGeneratedReportsComponent', () => {
  let component: UserGeneratedReportsComponent;
  let fixture: ComponentFixture<UserGeneratedReportsComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [UserGeneratedReportsComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UserGeneratedReportsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
