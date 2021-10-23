import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { CustomerGroupDetailContainerComponent } from './customer-group-detail-container.component';

describe('CustomerGroupDetailContainerComponent', () => {
  let component: CustomerGroupDetailContainerComponent;
  let fixture: ComponentFixture<CustomerGroupDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ CustomerGroupDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(CustomerGroupDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
