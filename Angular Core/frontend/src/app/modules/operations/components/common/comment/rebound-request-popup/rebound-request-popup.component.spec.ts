import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ReboundRequestPopupComponent } from './rebound-request-popup.component';

describe('ReboundRequestPopupComponent', () => {
  let component: ReboundRequestPopupComponent;
  let fixture: ComponentFixture<ReboundRequestPopupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ReboundRequestPopupComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ReboundRequestPopupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
