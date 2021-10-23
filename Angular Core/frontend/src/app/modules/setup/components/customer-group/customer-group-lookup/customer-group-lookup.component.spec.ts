import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CustomerGroupLookupComponent } from './customer-group-lookup.component';

describe('CustomerGroupLookupComponent', () => {
  let component: CustomerGroupLookupComponent;
  let fixture: ComponentFixture<CustomerGroupLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CustomerGroupLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CustomerGroupLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
