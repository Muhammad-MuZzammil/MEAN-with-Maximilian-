import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { BeneficiaryGridComponent } from './beneficiary-grid.component';

describe('BeneficiaryGridComponent', () => {
  let component: BeneficiaryGridComponent;
  let fixture: ComponentFixture<BeneficiaryGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ BeneficiaryGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(BeneficiaryGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
