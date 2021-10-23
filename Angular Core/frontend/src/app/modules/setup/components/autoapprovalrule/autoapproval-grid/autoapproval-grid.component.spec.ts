import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { AutoapprovalGridComponent } from './autoapproval-grid.component';

describe('AutoapprovalGridComponent', () => {
  let component: AutoapprovalGridComponent;
  let fixture: ComponentFixture<AutoapprovalGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [AutoapprovalGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(AutoapprovalGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
