import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { USERGridComponent } from './user-grid.component';

describe('USERGridComponent', () => {
  let component: USERGridComponent;
  let fixture: ComponentFixture<USERGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ USERGridComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(USERGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
