import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { ProductTypeDetailContainerComponent } from './product-type-detail-container.component';

describe('ProductTypeDetailContainerComponent', () => {
  let component: ProductTypeDetailContainerComponent;
  let fixture: ComponentFixture<ProductTypeDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ ProductTypeDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(ProductTypeDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
