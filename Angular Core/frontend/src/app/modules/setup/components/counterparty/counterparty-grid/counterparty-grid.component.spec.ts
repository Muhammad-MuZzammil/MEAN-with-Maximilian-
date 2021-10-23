import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterpartyGridComponent } from './counterparty-grid.component';

describe('CounterpartyGridComponent', () => {
  let component: CounterpartyGridComponent;
  let fixture: ComponentFixture<CounterpartyGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterpartyGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterpartyGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
