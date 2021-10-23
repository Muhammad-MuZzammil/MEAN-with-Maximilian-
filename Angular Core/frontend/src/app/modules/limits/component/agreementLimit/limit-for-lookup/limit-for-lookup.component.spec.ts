import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitForLookupComponent } from './limit-for-lookup.component';

describe('LimitForLookupComponent', () => {
  let component: LimitForLookupComponent;
  let fixture: ComponentFixture<LimitForLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitForLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitForLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
