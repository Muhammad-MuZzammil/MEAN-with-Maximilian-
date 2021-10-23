import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { SecurityAdminFilterComponent } from './security-admin-filter.component';

describe('SecurityAdminFilterComponent', () => {
  let component: SecurityAdminFilterComponent;
  let fixture: ComponentFixture<SecurityAdminFilterComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [SecurityAdminFilterComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(SecurityAdminFilterComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
