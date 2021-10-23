import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { TransGuarantorReadonlyComponent } from './trans-guarantor-readonly.component';

describe('TransGuarantorReadonlyComponent', () => {
  let component: TransGuarantorReadonlyComponent;
  let fixture: ComponentFixture<TransGuarantorReadonlyComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [TransGuarantorReadonlyComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(TransGuarantorReadonlyComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
