import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitEntityLookupComponent } from './limit-entity-lookup.component';

describe('LimitEntityLookupComponent', () => {
  let component: LimitEntityLookupComponent;
  let fixture: ComponentFixture<LimitEntityLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitEntityLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitEntityLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
