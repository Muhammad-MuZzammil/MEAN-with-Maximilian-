import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { StandardRestrictionDetailContainerComponent } from './standard-restriction-detail-container.component';

describe('StandardRestrictionDetailContainerComponent', () => {
  let component: StandardRestrictionDetailContainerComponent;
  let fixture: ComponentFixture<StandardRestrictionDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ StandardRestrictionDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(StandardRestrictionDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
