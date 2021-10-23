import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { FieldNameLookupComponent } from './field-name-lookup.component';

describe('FieldNameLookupComponent', () => {
  let component: FieldNameLookupComponent;
  let fixture: ComponentFixture<FieldNameLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [FieldNameLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(FieldNameLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
