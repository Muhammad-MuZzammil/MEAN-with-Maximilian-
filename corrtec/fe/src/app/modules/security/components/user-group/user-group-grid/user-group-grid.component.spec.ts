import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UserGroupGridComponent } from './user-group-grid.component';

describe('UserGroupGridComponent', () => {
  let component: UserGroupGridComponent;
  let fixture: ComponentFixture<UserGroupGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ UserGroupGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UserGroupGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
