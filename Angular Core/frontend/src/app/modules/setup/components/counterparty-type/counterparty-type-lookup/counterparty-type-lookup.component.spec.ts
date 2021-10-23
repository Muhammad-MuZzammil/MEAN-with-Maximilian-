import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyTypeLookupComponent } from './counterparty-type-lookup.component';

describe('CounterpartyTypeLookupComponent', () => {
  let component: CounterpartyTypeLookupComponent;
  let fixture: ComponentFixture<CounterpartyTypeLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyTypeLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyTypeLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
