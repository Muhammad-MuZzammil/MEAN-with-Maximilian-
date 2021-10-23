import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { LacCheckComponent } from './lac-check.component';

describe('LacCheckComponent', () => {
  let component: LacCheckComponent;
  let fixture: ComponentFixture<LacCheckComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [LacCheckComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(LacCheckComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
