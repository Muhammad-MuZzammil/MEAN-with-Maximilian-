import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SiteLookupComponent } from './site-lookup.component';

describe('SiteLookupComponent', () => {
  let component: SiteLookupComponent;
  let fixture: ComponentFixture<SiteLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ SiteLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SiteLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
