import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitParametersDetailContainerComponent } from './limit-parameters-detail-container.component';

describe('LimitParametersDetailContainerComponent', () => {
  let component: LimitParametersDetailContainerComponent;
  let fixture: ComponentFixture<LimitParametersDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimitParametersDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitParametersDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
