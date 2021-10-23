import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { InternalLimitComponent } from './internal-limit.component';

describe('InternalLimitComponent', () => {
  let component: InternalLimitComponent;
  let fixture: ComponentFixture<InternalLimitComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [InternalLimitComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(InternalLimitComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
