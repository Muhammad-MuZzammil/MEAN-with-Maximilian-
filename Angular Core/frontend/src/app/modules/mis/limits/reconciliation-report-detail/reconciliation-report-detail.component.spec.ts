import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ReconciliationReportDetailComponent } from './reconciliation-report-detail.component';

describe('ReconciliationReportDetailComponent', () => {
  let component: ReconciliationReportDetailComponent;
  let fixture: ComponentFixture<ReconciliationReportDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ReconciliationReportDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ReconciliationReportDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
