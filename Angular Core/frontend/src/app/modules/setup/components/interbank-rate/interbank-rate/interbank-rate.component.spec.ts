import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { InterbankRateComponent } from './interbank-rate.component';

describe('InterbankRateComponent', () => {
  let component: InterbankRateComponent;
  let fixture: ComponentFixture<InterbankRateComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ InterbankRateComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(InterbankRateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
