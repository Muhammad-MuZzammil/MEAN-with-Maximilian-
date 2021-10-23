import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AgreementLimitDetailComponent } from './agreement-limit-detail.component';

describe('AgreementLimitDetailComponent', () => {
  let component: AgreementLimitDetailComponent;
  let fixture: ComponentFixture<AgreementLimitDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AgreementLimitDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AgreementLimitDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
