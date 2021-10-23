import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SlacFormComponent } from './slac-form.component';

describe('SlacFormComponent', () => {
  let component: SlacFormComponent;
  let fixture: ComponentFixture<SlacFormComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SlacFormComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SlacFormComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
