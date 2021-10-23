import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LgdLookupComponent } from './lgd-lookup.component';

describe('LgdLookupComponent', () => {
  let component: LgdLookupComponent;
  let fixture: ComponentFixture<LgdLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LgdLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LgdLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
