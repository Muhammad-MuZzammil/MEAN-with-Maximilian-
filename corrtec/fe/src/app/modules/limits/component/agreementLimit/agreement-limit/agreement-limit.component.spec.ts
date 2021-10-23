import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AgreementLimitComponent } from './agreement-limit.component';

describe('AgreementLimitComponent', () => {
  let component: AgreementLimitComponent;
  let fixture: ComponentFixture<AgreementLimitComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AgreementLimitComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AgreementLimitComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
