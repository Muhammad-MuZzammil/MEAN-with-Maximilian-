import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardRestrictionComponent } from './standard-restriction.component';

describe('StandardRestrictionComponent', () => {
  let component: StandardRestrictionComponent;
  let fixture: ComponentFixture<StandardRestrictionComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardRestrictionComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardRestrictionComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
