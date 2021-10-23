import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ExternalInternalBaseComponent } from './external-internal-base.component';

describe('ExternalInternalBaseComponent', () => {
  let component: ExternalInternalBaseComponent;
  let fixture: ComponentFixture<ExternalInternalBaseComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ExternalInternalBaseComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ExternalInternalBaseComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
