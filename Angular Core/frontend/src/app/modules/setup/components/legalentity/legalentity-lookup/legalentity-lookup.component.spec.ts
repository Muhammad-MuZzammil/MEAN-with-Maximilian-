import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LegalentityLookupComponent } from './legalentity-lookup.component';

describe('LegalentityLookupComponent', () => {
  let component: LegalentityLookupComponent;
  let fixture: ComponentFixture<LegalentityLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LegalentityLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LegalentityLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
