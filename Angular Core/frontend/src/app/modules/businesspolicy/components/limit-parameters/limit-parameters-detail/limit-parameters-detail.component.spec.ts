import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitParametersDetailComponent } from './limit-parameters-detail.component';

describe('LimitParametersDetailComponent', () => {
  let component: LimitParametersDetailComponent;
  let fixture: ComponentFixture<LimitParametersDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimitParametersDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitParametersDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
