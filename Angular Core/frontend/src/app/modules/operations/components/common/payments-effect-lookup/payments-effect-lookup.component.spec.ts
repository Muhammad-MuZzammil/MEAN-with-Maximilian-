import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PaymentsEffectLookupComponent } from './payments-effect-lookup.component';

describe('PaymentsEffectLookupComponent', () => {
  let component: PaymentsEffectLookupComponent;
  let fixture: ComponentFixture<PaymentsEffectLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [PaymentsEffectLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PaymentsEffectLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
