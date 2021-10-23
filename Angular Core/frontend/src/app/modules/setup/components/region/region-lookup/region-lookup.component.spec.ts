import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RegionLookupComponent } from './region-lookup.component';

describe('RegionLookupComponent', () => {
  let component: RegionLookupComponent;
  let fixture: ComponentFixture<RegionLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ RegionLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RegionLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
