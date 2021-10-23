import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CuLookupComponent } from './cu-lookup.component';

describe('CuLookupComponent', () => {
  let component: CuLookupComponent;
  let fixture: ComponentFixture<CuLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CuLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CuLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
