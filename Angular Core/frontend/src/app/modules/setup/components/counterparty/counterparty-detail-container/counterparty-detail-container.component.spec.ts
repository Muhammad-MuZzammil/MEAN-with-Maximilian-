import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyDetailContainerComponent } from './counterparty-detail-container.component';

describe('CounterpartyDetailContainerComponent', () => {
  let component: CounterpartyDetailContainerComponent;
  let fixture: ComponentFixture<CounterpartyDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
