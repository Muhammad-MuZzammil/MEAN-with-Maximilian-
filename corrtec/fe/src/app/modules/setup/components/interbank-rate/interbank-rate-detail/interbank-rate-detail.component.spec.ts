import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { InterbankRateDetailComponent } from './interbank-rate-detail.component';

describe('InterbankRateDetailComponent', () => {
  let component: InterbankRateDetailComponent;
  let fixture: ComponentFixture<InterbankRateDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ InterbankRateDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(InterbankRateDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
