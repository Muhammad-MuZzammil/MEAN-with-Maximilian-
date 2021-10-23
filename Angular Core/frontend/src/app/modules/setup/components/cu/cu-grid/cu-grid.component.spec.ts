import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CuGridComponent } from './cu-grid.component';

describe('CuGridComponent', () => {
  let component: CuGridComponent;
  let fixture: ComponentFixture<CuGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [CuGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CuGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
