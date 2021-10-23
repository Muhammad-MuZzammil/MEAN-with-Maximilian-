import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RestrictionLookupComponent } from './restriction-lookup.component';

describe('RestrictionLookupComponent', () => {
  let component: RestrictionLookupComponent;
  let fixture: ComponentFixture<RestrictionLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [RestrictionLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RestrictionLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
