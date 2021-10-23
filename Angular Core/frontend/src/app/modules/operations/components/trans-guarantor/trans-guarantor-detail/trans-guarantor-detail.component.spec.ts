import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TransGuarantorDetailComponent } from './trans-guarantor-detail.component';

describe('TransGuarantorDetailComponent', () => {
  let component: TransGuarantorDetailComponent;
  let fixture: ComponentFixture<TransGuarantorDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TransGuarantorDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TransGuarantorDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
