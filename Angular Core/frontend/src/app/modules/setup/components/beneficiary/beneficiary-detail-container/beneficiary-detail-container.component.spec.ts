import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { BeneficiaryDetailContainerComponent } from './beneficiary-detail-container.component';

describe('BeneficiaryDetailContainerComponent', () => {
  let component: BeneficiaryDetailContainerComponent;
  let fixture: ComponentFixture<BeneficiaryDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ BeneficiaryDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(BeneficiaryDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
