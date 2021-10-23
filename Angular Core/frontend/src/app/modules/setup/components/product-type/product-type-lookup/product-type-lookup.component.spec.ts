import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ProductTypeLookupComponent } from './product-type-lookup.component';

describe('ProductTypeLookupComponent', () => {
  let component: ProductTypeLookupComponent;
  let fixture: ComponentFixture<ProductTypeLookupComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ProductTypeLookupComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ProductTypeLookupComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
