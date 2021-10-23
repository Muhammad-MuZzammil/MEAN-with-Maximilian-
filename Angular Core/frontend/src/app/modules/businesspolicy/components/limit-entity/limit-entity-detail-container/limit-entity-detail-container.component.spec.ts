import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimitEntityDetailContainerComponent } from './limit-entity-detail-container.component';

describe('LimitEntityDetailContainerComponent', () => {
  let component: LimitEntityDetailContainerComponent;
  let fixture: ComponentFixture<LimitEntityDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimitEntityDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimitEntityDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
