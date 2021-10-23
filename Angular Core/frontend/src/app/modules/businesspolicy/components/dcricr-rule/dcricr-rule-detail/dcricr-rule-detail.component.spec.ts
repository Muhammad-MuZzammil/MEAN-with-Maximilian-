import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DcricrRuleDetailComponent } from './dcricr-rule-detail.component';

describe('DcricrRuleDetailComponent', () => {
  let component: DcricrRuleDetailComponent;
  let fixture: ComponentFixture<DcricrRuleDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DcricrRuleDetailComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DcricrRuleDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
