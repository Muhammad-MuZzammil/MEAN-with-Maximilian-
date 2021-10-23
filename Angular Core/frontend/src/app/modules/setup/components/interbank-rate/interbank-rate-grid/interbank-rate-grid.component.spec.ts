import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { InterbankRateGridComponent } from './interbank-rate-grid.component';

describe('InterbankRateGridComponent', () => {
  let component: InterbankRateGridComponent;
  let fixture: ComponentFixture<InterbankRateGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ InterbankRateGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(InterbankRateGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
