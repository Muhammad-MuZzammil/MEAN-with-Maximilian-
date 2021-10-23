import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ApplicableFeeComponent } from './applicable-fee.component';

describe('ApplicableFeeComponent', () => {
  let component: ApplicableFeeComponent;
  let fixture: ComponentFixture<ApplicableFeeComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ApplicableFeeComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ApplicableFeeComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
