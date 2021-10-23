import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UserGeneratedReportsContainerComponent } from './user-generated-reports-container.component';

describe('UserGeneratedReportsContainerComponent', () => {
  let component: UserGeneratedReportsContainerComponent;
  let fixture: ComponentFixture<UserGeneratedReportsContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [UserGeneratedReportsContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UserGeneratedReportsContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
