import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ExternalLimitComponent } from './external-limit.component';

describe('ExternalLimitComponent', () => {
  let component: ExternalLimitComponent;
  let fixture: ComponentFixture<ExternalLimitComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ExternalLimitComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ExternalLimitComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
