import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SystemGridComponent } from './system-grid.component';

describe('SystemGridComponent', () => {
  let component: SystemGridComponent;
  let fixture: ComponentFixture<SystemGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SystemGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SystemGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
