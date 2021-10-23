import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DcricrRuleDetailContainerComponent } from './dcricr-rule-detail-container.component';

describe('DcricrRuleDetailContainerComponent', () => {
  let component: DcricrRuleDetailContainerComponent;
  let fixture: ComponentFixture<DcricrRuleDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DcricrRuleDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DcricrRuleDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
