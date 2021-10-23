import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitsMisComponent } from './limits-mis.component';

describe('LimitsMisComponent', () => {
  let component: LimitsMisComponent;
  let fixture: ComponentFixture<LimitsMisComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LimitsMisComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitsMisComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
