import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AgreementLimitGridComponent } from './agreement-limit-grid.component';

describe('AgreementLimitGridComponent', () => {
  let component: AgreementLimitGridComponent;
  let fixture: ComponentFixture<AgreementLimitGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AgreementLimitGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AgreementLimitGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
