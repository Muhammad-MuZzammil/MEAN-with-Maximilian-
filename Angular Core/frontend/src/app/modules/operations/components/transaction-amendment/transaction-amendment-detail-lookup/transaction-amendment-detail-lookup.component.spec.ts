import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TransactionAmendmentDetailLookupComponent } from './transaction-amendment-detail-lookup.component';

describe('TransactionAmendmentDetailLookupComponent', () => {
  let component: TransactionAmendmentDetailLookupComponent;
  let fixture: ComponentFixture<TransactionAmendmentDetailLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TransactionAmendmentDetailLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(
      TransactionAmendmentDetailLookupComponent
    );
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
