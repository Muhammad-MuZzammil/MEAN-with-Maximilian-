import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ReservedLimitLookupComponent } from './reserved-limit-lookup.component';

describe('ReservedLimitLookupComponent', () => {
  let component: ReservedLimitLookupComponent;
  let fixture: ComponentFixture<ReservedLimitLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ReservedLimitLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ReservedLimitLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
