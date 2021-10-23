import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AutoapprovalDetailContainerComponent } from './autoapproval-detail-container.component';

describe('AutoapprovalDetailContainerComponent', () => {
  let component: AutoapprovalDetailContainerComponent;
  let fixture: ComponentFixture<AutoapprovalDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AutoapprovalDetailContainerComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AutoapprovalDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
