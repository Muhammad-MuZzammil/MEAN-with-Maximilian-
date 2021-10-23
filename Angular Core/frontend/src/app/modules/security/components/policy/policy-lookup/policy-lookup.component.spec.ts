import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { PolicyLookupComponent } from './policy-lookup.component';

describe('PolicyLookupComponent', () => {
  let component: PolicyLookupComponent;
  let fixture: ComponentFixture<PolicyLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ PolicyLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(PolicyLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
