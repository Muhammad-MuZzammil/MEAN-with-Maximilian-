import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AutoapprovalDetailComponent } from './autoapproval-detail.component';

describe('AutoapprovalDetailComponent', () => {
  let component: AutoapprovalDetailComponent;
  let fixture: ComponentFixture<AutoapprovalDetailComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AutoapprovalDetailComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AutoapprovalDetailComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
