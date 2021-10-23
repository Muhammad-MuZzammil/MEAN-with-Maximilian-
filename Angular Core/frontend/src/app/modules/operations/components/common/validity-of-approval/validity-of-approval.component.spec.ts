import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ValidityOfApprovalComponent } from './validity-of-approval.component';

describe('ValidityOfApprovalComponent', () => {
  let component: ValidityOfApprovalComponent;
  let fixture: ComponentFixture<ValidityOfApprovalComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ValidityOfApprovalComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ValidityOfApprovalComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
