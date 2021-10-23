import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DsrGridComponent } from './dsr-grid.component';

describe('DsrGridComponent', () => {
  let component: DsrGridComponent;
  let fixture: ComponentFixture<DsrGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DsrGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DsrGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
