import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DcricrRuleComponent } from './dcricr-rule.component';

describe('DcricrRuleComponent', () => {
  let component: DcricrRuleComponent;
  let fixture: ComponentFixture<DcricrRuleComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DcricrRuleComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DcricrRuleComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
