import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterPartyTypeGridComponent } from './counterparty-type-grid.component';

describe('CptypeGridComponent', () => {
  let component: CounterPartyTypeGridComponent;
  let fixture: ComponentFixture<CounterPartyTypeGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterPartyTypeGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterPartyTypeGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
