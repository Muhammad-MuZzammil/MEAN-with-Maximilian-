import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SystemParametersDetailContainerComponent } from './system-parameters-detail-container.component';

describe('SystemParametersDetailContainerComponent', () => {
  let component: SystemParametersDetailContainerComponent;
  let fixture: ComponentFixture<SystemParametersDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SystemParametersDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SystemParametersDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
