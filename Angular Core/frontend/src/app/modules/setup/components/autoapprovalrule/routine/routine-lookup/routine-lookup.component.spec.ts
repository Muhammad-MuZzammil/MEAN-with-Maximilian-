import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { RoutineLookupComponent } from './routine-lookup.component';

describe('RoutineLookupComponent', () => {
  let component: RoutineLookupComponent;
  let fixture: ComponentFixture<RoutineLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [RoutineLookupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(RoutineLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
