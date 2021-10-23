import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CounterPartyTypeDetailContainerComponent } from './counterparty-type-detail-container.component';

describe('CptypeDetailContainerComponent', () => {
  let component:CounterPartyTypeDetailContainerComponent;
  let fixture: ComponentFixture<CounterPartyTypeDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CounterPartyTypeDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CounterPartyTypeDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
