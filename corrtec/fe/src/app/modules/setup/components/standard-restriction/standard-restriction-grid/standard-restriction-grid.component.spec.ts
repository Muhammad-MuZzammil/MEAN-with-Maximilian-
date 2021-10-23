import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardRestrictionGridComponent } from './standard-restriction-grid.component';

describe('StandardRestrictionGridComponent', () => {
  let component: StandardRestrictionGridComponent;
  let fixture: ComponentFixture<StandardRestrictionGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardRestrictionGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardRestrictionGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
