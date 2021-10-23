import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LimittypeGridComponent } from './limittype-grid.component';

describe('LimittypeGridComponent', () => {
  let component: LimittypeGridComponent;
  let fixture: ComponentFixture<LimittypeGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LimittypeGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LimittypeGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
