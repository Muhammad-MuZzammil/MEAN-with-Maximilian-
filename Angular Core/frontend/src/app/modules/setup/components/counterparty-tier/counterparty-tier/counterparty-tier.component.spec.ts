import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyTierComponent } from './counterparty-tier.component';

describe('CounterpartyTierComponent', () => {
  let component: CounterpartyTierComponent;
  let fixture: ComponentFixture<CounterpartyTierComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyTierComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyTierComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
