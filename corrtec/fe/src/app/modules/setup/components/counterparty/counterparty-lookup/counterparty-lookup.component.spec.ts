import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyLookupComponent } from './counterparty-lookup.component';

describe('CounterpartyLookupComponent', () => {
  let component: CounterpartyLookupComponent;
  let fixture: ComponentFixture<CounterpartyLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
