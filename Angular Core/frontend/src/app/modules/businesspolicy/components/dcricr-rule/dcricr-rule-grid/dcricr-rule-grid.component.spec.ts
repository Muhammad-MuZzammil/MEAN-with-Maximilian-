import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DcricrRuleGridComponent } from './dcricr-rule-grid.component';

describe('DcricrRuleGridComponent', () => {
  let component: DcricrRuleGridComponent;
  let fixture: ComponentFixture<DcricrRuleGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ DcricrRuleGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DcricrRuleGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
