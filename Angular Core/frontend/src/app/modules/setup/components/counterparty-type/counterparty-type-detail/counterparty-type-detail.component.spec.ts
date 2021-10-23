import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterPartyTypeDetailComponent } from './counterparty-type-detail.component';

describe('CptypeDetailComponent', () => {
  let component: CounterPartyTypeDetailComponent;
  let fixture: ComponentFixture<CounterPartyTypeDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterPartyTypeDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterPartyTypeDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
