import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimittypeLookupComponent } from './limittype-lookup.component';

describe('LimittypeLookupComponent', () => {
  let component: LimittypeLookupComponent;
  let fixture: ComponentFixture<LimittypeLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimittypeLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimittypeLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
