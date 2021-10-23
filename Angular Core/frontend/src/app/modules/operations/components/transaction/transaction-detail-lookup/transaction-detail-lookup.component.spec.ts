import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TransactionDetailLookupComponent } from './transaction-detail-lookup.component';

describe('TransactionDetailLookupComponent', () => {
  let component: TransactionDetailLookupComponent;
  let fixture: ComponentFixture<TransactionDetailLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TransactionDetailLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TransactionDetailLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
