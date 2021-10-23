import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitEntityDetailComponent } from './limit-entity-detail.component';

describe('LimitEntityDetailComponent', () => {
  let component: LimitEntityDetailComponent;
  let fixture: ComponentFixture<LimitEntityDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimitEntityDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitEntityDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
