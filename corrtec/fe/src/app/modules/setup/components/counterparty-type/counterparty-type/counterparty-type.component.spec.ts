import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterPartyTypeComponent } from './counterparty-type.component';

describe('CptypeComponent', () => {
  let component: CounterPartyTypeComponent;
  let fixture: ComponentFixture<CounterPartyTypeComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterPartyTypeComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterPartyTypeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
