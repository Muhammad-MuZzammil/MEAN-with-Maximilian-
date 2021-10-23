import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardRestrictionDetailComponent } from './standard-restriction-detail.component';

describe('StandardRestrictionDetailComponent', () => {
  let component: StandardRestrictionDetailComponent;
  let fixture: ComponentFixture<StandardRestrictionDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardRestrictionDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardRestrictionDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
