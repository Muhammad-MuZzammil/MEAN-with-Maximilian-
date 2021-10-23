import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { GlobalSearhDetailGridComponent } from './global-searh-detail-grid.component';

describe('GlobalSearhDetailGridComponent', () => {
  let component: GlobalSearhDetailGridComponent;
  let fixture: ComponentFixture<GlobalSearhDetailGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [GlobalSearhDetailGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(GlobalSearhDetailGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
