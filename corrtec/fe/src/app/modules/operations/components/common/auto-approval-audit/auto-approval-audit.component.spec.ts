import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AutoApprovalAuditComponent } from './auto-approval-audit.component';

describe('AutoApprovalAuditComponent', () => {
  let component: AutoApprovalAuditComponent;
  let fixture: ComponentFixture<AutoApprovalAuditComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AutoApprovalAuditComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AutoApprovalAuditComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
