import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyTierDetailContainerComponent } from './counterparty-tier-detail-container.component';

describe('CounterpartyTierDetailContainerComponent', () => {
  let component: CounterpartyTierDetailContainerComponent;
  let fixture: ComponentFixture<CounterpartyTierDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyTierDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyTierDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
