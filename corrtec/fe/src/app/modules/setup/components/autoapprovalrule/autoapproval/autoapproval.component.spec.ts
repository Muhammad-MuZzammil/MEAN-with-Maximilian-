import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AutoapprovalComponent } from './autoapproval.component';

describe('AutoapprovalComponent', () => {
  let component: AutoapprovalComponent;
  let fixture: ComponentFixture<AutoapprovalComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AutoapprovalComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AutoapprovalComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
