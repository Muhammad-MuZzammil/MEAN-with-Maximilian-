import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TransactionAllDetailComponent } from './transaction-all-detail.component';

describe('TransactionAllDetailComponent', () => {
  let component: TransactionAllDetailComponent;
  let fixture: ComponentFixture<TransactionAllDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TransactionAllDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TransactionAllDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
