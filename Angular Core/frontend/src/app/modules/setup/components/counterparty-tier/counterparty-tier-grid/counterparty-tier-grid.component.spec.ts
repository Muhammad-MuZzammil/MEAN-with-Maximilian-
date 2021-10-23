import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyTierGridComponent } from './counterparty-tier-grid.component';

describe('CounterpartyTierGridComponent', () => {
  let component: CounterpartyTierGridComponent;
  let fixture: ComponentFixture<CounterpartyTierGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyTierGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyTierGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
