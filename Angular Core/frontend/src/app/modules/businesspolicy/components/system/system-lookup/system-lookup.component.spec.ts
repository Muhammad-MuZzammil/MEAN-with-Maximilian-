import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SystemLookupComponent } from './system-lookup.component';

describe('SystemLookupComponent', () => {
  let component: SystemLookupComponent;
  let fixture: ComponentFixture<SystemLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SystemLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SystemLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
