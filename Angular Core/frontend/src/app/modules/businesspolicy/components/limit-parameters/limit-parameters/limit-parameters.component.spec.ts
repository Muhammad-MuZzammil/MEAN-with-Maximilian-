import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitParametersComponent } from './limit-parameters.component';

describe('LimitParametersComponent', () => {
  let component: LimitParametersComponent;
  let fixture: ComponentFixture<LimitParametersComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimitParametersComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitParametersComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
