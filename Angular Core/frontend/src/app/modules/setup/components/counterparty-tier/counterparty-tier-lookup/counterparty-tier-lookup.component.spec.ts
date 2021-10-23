import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyTierLookupComponent } from './counterparty-tier-lookup.component';

describe('CounterpartyTierLookupComponent', () => {
  let component: CounterpartyTierLookupComponent;
  let fixture: ComponentFixture<CounterpartyTierLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyTierLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyTierLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
