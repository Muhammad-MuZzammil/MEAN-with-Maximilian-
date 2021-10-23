import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ExposureMisComponent } from './exposure-mis.component';

describe('ExposureMisComponent', () => {
  let component: ExposureMisComponent;
  let fixture: ComponentFixture<ExposureMisComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ExposureMisComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ExposureMisComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
