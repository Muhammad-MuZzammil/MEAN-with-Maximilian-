import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyTierDetailComponent } from './counterparty-tier-detail.component';

describe('CounterpartyTierDetailComponent', () => {
  let component: CounterpartyTierDetailComponent;
  let fixture: ComponentFixture<CounterpartyTierDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyTierDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyTierDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
