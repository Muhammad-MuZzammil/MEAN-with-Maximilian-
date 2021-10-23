import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ConditionsAsLookupComponent } from './conditions-as-lookup.component';

describe('ConditionsAsLookupComponent', () => {
  let component: ConditionsAsLookupComponent;
  let fixture: ComponentFixture<ConditionsAsLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ConditionsAsLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ConditionsAsLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
