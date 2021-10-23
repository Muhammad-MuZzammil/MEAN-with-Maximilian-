import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ApprovedLimitExcessViolationComponent } from './approved-limit-excess-violation.component';

describe('ApprovedLimitExcessViolationComponent', () => {
  let component: ApprovedLimitExcessViolationComponent;
  let fixture: ComponentFixture<ApprovedLimitExcessViolationComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ApprovedLimitExcessViolationComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ApprovedLimitExcessViolationComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
