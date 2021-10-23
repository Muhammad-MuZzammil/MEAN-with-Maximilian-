import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SetupLogComponent } from './setup-log.component';

describe('SetupLogComponent', () => {
  let component: SetupLogComponent;
  let fixture: ComponentFixture<SetupLogComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SetupLogComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SetupLogComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
