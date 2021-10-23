import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LgdGridComponent } from './lgd-grid.component';

describe('LgdGridComponent', () => {
  let component: LgdGridComponent;
  let fixture: ComponentFixture<LgdGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ LgdGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LgdGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
