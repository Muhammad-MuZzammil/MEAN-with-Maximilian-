import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SlacComponent } from './slac.component';

describe('SlacComponent', () => {
  let component: SlacComponent;
  let fixture: ComponentFixture<SlacComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SlacComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SlacComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
