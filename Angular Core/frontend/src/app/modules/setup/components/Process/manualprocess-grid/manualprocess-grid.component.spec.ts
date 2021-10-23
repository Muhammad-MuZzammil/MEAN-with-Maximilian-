import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ManualprocessGridComponent } from './manualprocess-grid.component';

describe('ManualprocessGridComponent', () => {
  let component: ManualprocessGridComponent;
  let fixture: ComponentFixture<ManualprocessGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ManualprocessGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ManualprocessGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
