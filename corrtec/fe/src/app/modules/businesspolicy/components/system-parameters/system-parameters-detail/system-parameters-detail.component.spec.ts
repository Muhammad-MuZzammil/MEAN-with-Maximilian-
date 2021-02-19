import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SystemParametersDetailComponent } from './system-parameters-detail.component';

describe('SystemParametersDetailComponent', () => {
  let component: SystemParametersDetailComponent;
  let fixture: ComponentFixture<SystemParametersDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SystemParametersDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SystemParametersDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
