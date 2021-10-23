import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AmendmentEffectsLookupComponent } from './amendment-effects-lookup.component';

describe('AmendmentEffectsLookupComponent', () => {
  let component: AmendmentEffectsLookupComponent;
  let fixture: ComponentFixture<AmendmentEffectsLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AmendmentEffectsLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AmendmentEffectsLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
