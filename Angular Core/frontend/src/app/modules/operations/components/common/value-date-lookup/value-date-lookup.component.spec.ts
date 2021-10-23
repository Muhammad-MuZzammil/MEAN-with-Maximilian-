import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ValueDateLookupComponent } from './value-date-lookup.component';

describe('ValueDateLookupComponent', () => {
  let component: ValueDateLookupComponent;
  let fixture: ComponentFixture<ValueDateLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ValueDateLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ValueDateLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
