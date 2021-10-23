import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealtypeLookupComponent } from './dealtype-lookup.component';

describe('DealtypeLookupComponent', () => {
  let component: DealtypeLookupComponent;
  let fixture: ComponentFixture<DealtypeLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DealtypeLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealtypeLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
