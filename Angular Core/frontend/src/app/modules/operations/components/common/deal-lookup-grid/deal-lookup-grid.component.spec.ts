import { async, ComponentFixture, TestBed } from '@angular/core/testing';

import { DealLookupGridComponent } from './deal-lookup-grid.component';

describe('DealLookupGridComponent', () => {
  let component: DealLookupGridComponent;
  let fixture: ComponentFixture<DealLookupGridComponent>;

  beforeEach(async(() => {
    TestBed.configureTestingModule({
      declarations: [DealLookupGridComponent]
    }).compileComponents();
  }));

  beforeEach(() => {
    fixture = TestBed.createComponent(DealLookupGridComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
