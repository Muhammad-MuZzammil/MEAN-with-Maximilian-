import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LookupComponent } from './lookup.component';
import { Currency } from 'app/modules/setup/components/currency/currency';

describe('LookupComponent', () => {
  let component: LookupComponent<Currency>;
  let fixture: ComponentFixture<LookupComponent<Currency>>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
