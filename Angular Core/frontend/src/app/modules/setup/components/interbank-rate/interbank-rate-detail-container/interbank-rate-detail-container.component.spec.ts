import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { InterbankRateDetailContainerComponent } from './interbank-rate-detail-container.component';

describe('InterbankRateDetailContainerComponent', () => {
  let component: InterbankRateDetailContainerComponent;
  let fixture: ComponentFixture<InterbankRateDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ InterbankRateDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(InterbankRateDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
