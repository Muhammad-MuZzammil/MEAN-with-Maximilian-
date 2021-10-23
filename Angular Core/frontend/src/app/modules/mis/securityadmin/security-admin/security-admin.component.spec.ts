import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SecurityAdminComponent } from './security-admin.component';

describe('SecurityAdminComponent', () => {
  let component: SecurityAdminComponent;
  let fixture: ComponentFixture<SecurityAdminComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SecurityAdminComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SecurityAdminComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
