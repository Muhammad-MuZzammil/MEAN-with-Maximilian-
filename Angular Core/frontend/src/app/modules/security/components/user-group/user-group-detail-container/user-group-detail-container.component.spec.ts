import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { UserGroupDetailContainerComponent } from './user-group-detail-container.component';

describe('UserGroupDetailContainerComponent', () => {
  let component: UserGroupDetailContainerComponent;
  let fixture: ComponentFixture<UserGroupDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ UserGroupDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(UserGroupDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
