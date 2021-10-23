import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealDistBookedGridComponent } from './deal-dist-booked-grid.component';

describe('DealDistBookedGridComponent', () => {
  let component: DealDistBookedGridComponent;
  let fixture: ComponentFixture<DealDistBookedGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealDistBookedGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealDistBookedGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
