import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { GoodsDetailContainerComponent } from './goods-detail-container.component';

describe('GoodsDetailContainerComponent', () => {
  let component: GoodsDetailContainerComponent;
  let fixture: ComponentFixture<GoodsDetailContainerComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [ GoodsDetailContainerComponent ]
    })
    .compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(GoodsDetailContainerComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
