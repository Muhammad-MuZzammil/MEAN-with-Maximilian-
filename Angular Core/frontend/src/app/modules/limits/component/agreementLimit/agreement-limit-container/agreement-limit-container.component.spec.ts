import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AgreementLimitContainerComponent } from './agreement-limit-container.component';

describe('AgreementLimitContainerComponent', () => {
  let component: AgreementLimitContainerComponent;
  let fixture: ComponentFixture<AgreementLimitContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AgreementLimitContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AgreementLimitContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
