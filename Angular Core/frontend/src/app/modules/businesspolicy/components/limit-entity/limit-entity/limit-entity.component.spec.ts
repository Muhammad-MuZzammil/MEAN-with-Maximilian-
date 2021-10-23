import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitEntityComponent } from './limit-entity.component';

describe('LimitEntityComponent', () => {
  let component: LimitEntityComponent;
  let fixture: ComponentFixture<LimitEntityComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimitEntityComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitEntityComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
