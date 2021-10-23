import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealtypeGridComponent } from './dealtype-grid.component';

describe('DealtypeGridComponent', () => {
  let component: DealtypeGridComponent;
  let fixture: ComponentFixture<DealtypeGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealtypeGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealtypeGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
