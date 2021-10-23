import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ChangePasswordDetailComponent } from './change-password-detail.component';

describe('ChangePasswordDetailComponent', () => {
  let component: ChangePasswordDetailComponent;
  let fixture: ComponentFixture<ChangePasswordDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ChangePasswordDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ChangePasswordDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
