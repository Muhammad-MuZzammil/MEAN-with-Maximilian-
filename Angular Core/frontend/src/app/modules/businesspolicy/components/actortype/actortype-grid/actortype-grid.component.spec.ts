import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ActortypeGridComponent } from './actortype-grid.component';

describe('ActortypeGridComponent', () => {
  let component: ActortypeGridComponent;
  let fixture: ComponentFixture<ActortypeGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ActortypeGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ActortypeGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
